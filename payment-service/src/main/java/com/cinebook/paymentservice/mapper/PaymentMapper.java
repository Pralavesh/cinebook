
package com.cinebook.paymentservice.mapper;

import com.cinebook.paymentservice.dto.PaymentResponseDTO;
import com.cinebook.paymentservice.entity.Payment;

public class PaymentMapper {

    public static PaymentResponseDTO toResponseDTO(Payment payment) {

        PaymentResponseDTO response = new PaymentResponseDTO();

        response.setId(payment.getId());
        response.setTransactionReference(payment.getTransactionReference());
        response.setBookingId(payment.getBookingId());
        response.setAmount(payment.getAmount());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setStatus(payment.getStatus());
        response.setCreatedAt(payment.getCreatedAt());
        response.setUpdatedAt(payment.getUpdatedAt());

        return response;
    }
}
