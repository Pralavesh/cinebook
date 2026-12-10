
package com.cinebook.paymentservice.service;

import com.cinebook.paymentservice.client.BookingServiceClient;
import com.cinebook.paymentservice.client.dto.BookingDetailsResponse;
import com.cinebook.paymentservice.dto.PaymentRequestDTO;
import com.cinebook.paymentservice.dto.PaymentResponseDTO;
import com.cinebook.paymentservice.entity.Payment;
import com.cinebook.paymentservice.entity.PaymentStatus;
import com.cinebook.paymentservice.exception.BookingNotPayableException;
import com.cinebook.paymentservice.exception.PaymentNotFoundException;
import com.cinebook.paymentservice.mapper.PaymentMapper;
import com.cinebook.paymentservice.repository.PaymentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingServiceClient bookingServiceClient;

    public PaymentService(
            PaymentRepository paymentRepository,
            BookingServiceClient bookingServiceClient) {

        this.paymentRepository = paymentRepository;
        this.bookingServiceClient = bookingServiceClient;
    }

    public PaymentResponseDTO initiatePayment(PaymentRequestDTO request) {

        // 1. Fetch booking details
        BookingDetailsResponse booking =
                bookingServiceClient.getBooking(request.getBookingId());

        // 2. Validate booking status
        if (!"PENDING".equals(booking.getStatus())) {
            throw new BookingNotPayableException(
                    "Only pending bookings can be paid."
            );
        }

        // 3. Validate booking amount
        BigDecimal amount = booking.getTotalAmount();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BookingNotPayableException(
                    "Booking amount must be greater than zero."
            );
        }

        // 4. Create payment
        Payment payment = new Payment();

        payment.setTransactionReference(
                UUID.randomUUID().toString()
        );

        payment.setBookingId(booking.getId());
        payment.setAmount(amount);
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus(PaymentStatus.PENDING);

        paymentRepository.save(payment);

        // 5. Simulate payment processing

        if (amount.compareTo(new BigDecimal("1000.00")) <= 0) {

            payment.setStatus(PaymentStatus.SUCCESS);

            // Confirm booking after successful payment
            bookingServiceClient.confirmBooking(booking.getId());

        } else {

            payment.setStatus(PaymentStatus.FAILED);

            // Cancel booking after payment failure
            bookingServiceClient.cancelBooking(booking.getId());;
        }


        // 6. Save final payment status
        Payment savedPayment = paymentRepository.save(payment);

        return PaymentMapper.toResponseDTO(savedPayment);
    }

    public List<PaymentResponseDTO> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(PaymentMapper::toResponseDTO)
                .toList();
    }

    public PaymentResponseDTO getPaymentById(Long id) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new PaymentNotFoundException(id));

        return PaymentMapper.toResponseDTO(payment);
    }

    public PaymentResponseDTO getPaymentByReference(String reference) {

        Payment payment = paymentRepository
                .findByTransactionReference(reference)
                .orElseThrow(() -> new PaymentNotFoundException(reference));

        return PaymentMapper.toResponseDTO(payment);
    }

    public List<PaymentResponseDTO> getPaymentsByBookingId(Long bookingId) {

        return paymentRepository.findByBookingId(bookingId)
                .stream()
                .map(PaymentMapper::toResponseDTO)
                .toList();
    }

}
