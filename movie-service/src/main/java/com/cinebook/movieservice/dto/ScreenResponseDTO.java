package com.cinebook.movieservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScreenResponseDTO {

    private Long id;
    private String screenName;
    private String screenType;
    private Integer totalSeats;
    private Long theatreId;
    private String theatreName;

    // Generate getters and setters
}