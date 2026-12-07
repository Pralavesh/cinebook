package com.cinebook.movieservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class MovieResponseDTO {

    private Long id;
    private String title;
    private String genre;
    private String language;
    private Double rating;

}