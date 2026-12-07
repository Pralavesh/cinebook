
package com.cinebook.paymentservice.dto;

import com.cinebook.paymentservice.entity.PaymentMethod;
import com.cinebook.paymentservice.entity.PaymentStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class PaymentResponseDTO {

    private Long id;
    private String transactionReference;
    private Long bookingId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Generate getters and setters using IntelliJ.
}
