
package com.cinebook.bookingservice.mapper;

import com.cinebook.bookingservice.dto.BookingResponseDTO;
import com.cinebook.bookingservice.entity.Booking;
import com.cinebook.bookingservice.entity.BookingSeat;

import java.util.List;

public class BookingMapper {

    public static BookingResponseDTO toResponseDTO(Booking booking) {

        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setId(booking.getId());
        dto.setBookingReference(booking.getBookingReference());
        dto.setUserId(booking.getUserId());
        dto.setShowId(booking.getShowId());

        List<Long> seatIds = booking.getBookingSeats()
                .stream()
                .map(BookingSeat::getSeatId)
                .toList();

        dto.setSeatIds(seatIds);
        dto.setTotalAmount(booking.getTotalAmount());
        dto.setStatus(booking.getStatus());
        dto.setCreatedAt(booking.getCreatedAt());

        return dto;
    }
}
