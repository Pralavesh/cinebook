
package com.cinebook.movieservice.exception;

public class ShowNotFoundException extends RuntimeException {

    public ShowNotFoundException(Long id) {
        super("Show not found with ID: " + id);
    }
}
