
package com.cinebook.paymentservice.controller;

import com.cinebook.paymentservice.dto.PaymentRequestDTO;
import com.cinebook.paymentservice.dto.PaymentResponseDTO;
import com.cinebook.paymentservice.service.PaymentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Initiate payment
    @PostMapping
    public ResponseEntity<PaymentResponseDTO> initiatePayment(
            @Valid @RequestBody PaymentRequestDTO request) {

        PaymentResponseDTO response =
                paymentService.initiatePayment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get all payments
    @GetMapping
    public ResponseEntity<List<PaymentResponseDTO>> getAllPayments() {

        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    // Get payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponseDTO> getPaymentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }

    // Get payment by transaction reference
    @GetMapping("/reference/{reference}")
    public ResponseEntity<PaymentResponseDTO> getPaymentByReference(
            @PathVariable String reference) {

        return ResponseEntity.ok(
                paymentService.getPaymentByReference(reference)
        );
    }

    // Get payments by booking ID
    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<PaymentResponseDTO>> getPaymentsByBookingId(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                paymentService.getPaymentsByBookingId(bookingId)
        );
    }
}
