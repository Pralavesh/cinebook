package com.cinebook.movieservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScreenRequestDTO {

    @NotBlank(message = "Screen name is required")
    private String screenName;

    @NotBlank(message = "Screen type is required")
    private String screenType;

    @NotNull(message = "Total seats is required")
    @Positive(message = "Total seats must be greater than zero")
    private Integer totalSeats;

    @NotNull(message = "Theatre ID is required")
    @Positive(message = "Theatre ID must be positive")
    private Long theatreId;

    // Generate getters and setters
}