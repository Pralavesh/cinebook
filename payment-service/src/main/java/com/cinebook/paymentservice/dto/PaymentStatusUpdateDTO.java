
package com.cinebook.paymentservice.dto;

import com.cinebook.paymentservice.entity.PaymentStatus;
import jakarta.validation.constraints.NotNull;

public class PaymentStatusUpdateDTO {

    @NotNull(message = "Payment status is required")
    private PaymentStatus status;

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
