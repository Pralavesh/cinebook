
package com.cinebook.movieservice.exception;

public class InvalidShowTimeException extends RuntimeException {

    public InvalidShowTimeException() {
        super("End time must be after start time");
    }
}
