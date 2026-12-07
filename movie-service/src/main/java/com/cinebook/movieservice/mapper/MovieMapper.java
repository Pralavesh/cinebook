package com.cinebook.movieservice.mapper;

import com.cinebook.movieservice.dto.MovieRequestDTO;
import com.cinebook.movieservice.dto.MovieResponseDTO;
import com.cinebook.movieservice.entity.Movie;

public class MovieMapper {

    public static Movie toEntity(MovieRequestDTO dto) {

        Movie movie = new Movie();

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setGenre(dto.getGenre());
        movie.setLanguage(dto.getLanguage());
        movie.setDurationMinutes(dto.getDurationMinutes());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setRating(dto.getRating());

        return movie;
    }

    public static MovieResponseDTO toResponseDTO(Movie movie) {

        MovieResponseDTO dto = new MovieResponseDTO();

        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setLanguage(movie.getLanguage());
        dto.setRating(movie.getRating());

        return dto;
    }
}