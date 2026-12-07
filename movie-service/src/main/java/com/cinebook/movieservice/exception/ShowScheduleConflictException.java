
package com.cinebook.movieservice.exception;

public class ShowScheduleConflictException extends RuntimeException {

    public ShowScheduleConflictException() {
        super("Another show is already scheduled during this time on this screen");
    }
}
