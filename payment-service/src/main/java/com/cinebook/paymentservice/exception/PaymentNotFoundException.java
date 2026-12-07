
package com.cinebook.paymentservice.exception;

public class PaymentNotFoundException extends RuntimeException {

    public PaymentNotFoundException(Long id) {
        super("Payment not found with ID: " + id);
    }

    public PaymentNotFoundException(String reference) {
        super("Payment not found with transaction reference: " + reference);
    }
}
