
package com.cinebook.movieservice.exception;

public class SeatNotFoundException extends RuntimeException {

    public SeatNotFoundException(Long id) {
        super("Seat not found with ID: " + id);
    }
}
