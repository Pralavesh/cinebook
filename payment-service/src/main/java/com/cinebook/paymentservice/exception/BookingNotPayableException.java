
package com.cinebook.paymentservice.exception;

public class BookingNotPayableException extends RuntimeException {

    public BookingNotPayableException(String message) {
        super(message);
    }
}
