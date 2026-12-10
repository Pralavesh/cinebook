
package com.cinebook.bookingservice.service;

import com.cinebook.bookingservice.client.MovieServiceClient;
import com.cinebook.bookingservice.client.UserServiceClient;
import com.cinebook.bookingservice.client.dto.SeatDetailsResponse;
import com.cinebook.bookingservice.client.dto.ShowDetailsResponse;
import com.cinebook.bookingservice.dto.BookingRequestDTO;
import com.cinebook.bookingservice.dto.BookingResponseDTO;
import com.cinebook.bookingservice.entity.Booking;
import com.cinebook.bookingservice.entity.BookingSeat;
import com.cinebook.bookingservice.entity.BookingStatus;
import com.cinebook.bookingservice.exception.BookingNotFoundException;
import com.cinebook.bookingservice.exception.InvalidBookingException;
import com.cinebook.bookingservice.exception.SeatAlreadyBookedException;
import com.cinebook.bookingservice.mapper.BookingMapper;
import com.cinebook.bookingservice.repository.BookingRepository;

import com.cinebook.bookingservice.repository.BookingSeatRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final UserServiceClient userServiceClient;
    private final MovieServiceClient movieServiceClient;
    private final SeatLockService seatLockService;

    public BookingService(
            BookingRepository bookingRepository,
            BookingSeatRepository bookingSeatRepository,
            UserServiceClient userServiceClient,
            MovieServiceClient movieServiceClient,
            SeatLockService seatLockService) {

        this.bookingRepository = bookingRepository;
        this.bookingSeatRepository = bookingSeatRepository;
        this.userServiceClient = userServiceClient;
        this.movieServiceClient = movieServiceClient;
        this.seatLockService = seatLockService;
    }

    // Get all bookings
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getAllBookings() {

        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toResponseDTO)
                .toList();
    }

    // Get booking by ID
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingById(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        return BookingMapper.toResponseDTO(booking);
    }

    // Get booking by reference
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingByReference(String reference) {

        Booking booking = bookingRepository
                .findByBookingReference(reference)
                .orElseThrow(() ->
                        new BookingNotFoundException(reference));

        return BookingMapper.toResponseDTO(booking);
    }


    public BookingResponseDTO createBooking(BookingRequestDTO request) {

        // 1. Validate user
        userServiceClient.validateUser(request.getUserId());

        // 2. Retrieve show details
        ShowDetailsResponse show =
                movieServiceClient.getShow(request.getShowId());

        if (show == null || show.getTicketPrice() == null
                || show.getTicketPrice() <= 0) {
            throw new InvalidBookingException("Invalid show or ticket price");
        }

        // 3. Validate duplicate seat IDs in request
        Set<Long> uniqueSeatIds = new HashSet<>(request.getSeatIds());

        if (uniqueSeatIds.size() != request.getSeatIds().size()) {
            throw new InvalidBookingException(
                    "Duplicate seat IDs are not allowed");
        }

        // 4. Validate Redis seat-lock ownership
        for (Long seatId : uniqueSeatIds) {

            boolean lockedByUser = seatLockService.isSeatLockedByUser(
                    request.getShowId(),
                    seatId,
                    request.getUserId()
            );

            if (!lockedByUser) {
                throw new InvalidBookingException(
                        "Seat " + seatId +
                                " is not locked by you. Please lock it before booking."
                );
            }
        }

        // 4. Retrieve and validate seats
        for (Long seatId : uniqueSeatIds) {

            SeatDetailsResponse seat =
                    movieServiceClient.getSeat(seatId);

            if (seat == null || !show.getScreenId().equals(seat.getScreenId())) {
                throw new InvalidBookingException(
                        "Seat does not belong to the selected show's screen: "
                                + seatId);
            }

            // 5. Check whether seat is already booked
            if (bookingSeatRepository.existsByShowIdAndSeatId(
                    request.getShowId(), seatId)) {

                throw new SeatAlreadyBookedException(seatId);
            }
        }

        // 6. Calculate total amount
        BigDecimal ticketPrice = BigDecimal.valueOf(show.getTicketPrice());

        BigDecimal totalAmount = ticketPrice.multiply(
                BigDecimal.valueOf(uniqueSeatIds.size()));

        // 7. Create booking
        Booking booking = new Booking();

        booking.setBookingReference(
                UUID.randomUUID().toString());

        booking.setUserId(request.getUserId());
        booking.setShowId(request.getShowId());
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.PENDING);

        // 8. Create booking seat records
        for (Long seatId : uniqueSeatIds) {

            BookingSeat bookingSeat = new BookingSeat();

            bookingSeat.setBooking(booking);
            bookingSeat.setShowId(request.getShowId());
            bookingSeat.setSeatId(seatId);

            booking.getBookingSeats().add(bookingSeat);
        }

        // 9. Save booking
        Booking savedBooking = bookingRepository.saveAndFlush(booking);

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCommit() {

                        for (Long seatId : uniqueSeatIds) {

                            seatLockService.unlockSeat(
                                    request.getShowId(),
                                    seatId,
                                    request.getUserId()
                            );
                        }
                    }
                }
        );

        return BookingMapper.toResponseDTO(savedBooking);
    }

    public void cancelBooking(Long id) {

        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        if (booking.getStatus() == BookingStatus.CANCELLED
                || booking.getStatus() == BookingStatus.EXPIRED) {

            throw new InvalidBookingException(
                    "This booking cannot be cancelled");
        }

        // Release the seats
        booking.getBookingSeats().clear();

        // Update booking status
        booking.setStatus(BookingStatus.CANCELLED);

        bookingRepository.save(booking);
    }

    public void confirmBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new InvalidBookingException(
                    "Only pending bookings can be confirmed."
            );
        }

        booking.setStatus(BookingStatus.CONFIRMED);

        bookingRepository.save(booking);
    }

}
