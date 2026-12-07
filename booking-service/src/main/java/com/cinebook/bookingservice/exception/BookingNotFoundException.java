
package com.cinebook.bookingservice.exception;

public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(Long id) {
        super("Booking not found with ID: " + id);
    }

    public BookingNotFoundException(String reference) {
        super("Booking not found with reference: " + reference);
    }
}
