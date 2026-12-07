
package com.cinebook.movieservice.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class ShowRequestDTO {

    @NotNull(message = "Movie ID is required")
    @Positive
    private Long movieId;

    @NotNull(message = "Screen ID is required")
    @Positive
    private Long screenId;

    @NotNull(message = "Show date is required")
    @FutureOrPresent(message = "Show date cannot be in the past")
    private LocalDate showDate;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    @NotNull(message = "Ticket price is required")
    @DecimalMin(value = "0.01")
    private Double ticketPrice;

    // Generate getters and setters
}
