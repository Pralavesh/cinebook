package com.cinebook.movieservice.controller;

import com.cinebook.movieservice.dto.MovieRequestDTO;
import com.cinebook.movieservice.dto.MovieResponseDTO;
import com.cinebook.movieservice.service.MovieService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    public MovieResponseDTO addMovie(
            @Valid @RequestBody MovieRequestDTO dto) {

        return movieService.addMovie(dto);
    }

    @GetMapping
    public List<MovieResponseDTO> getAllMovies() {
        return movieService.getAllMovies();
    }

    @GetMapping("/{id}")
    public MovieResponseDTO getMovieById(@PathVariable Long id) {
        return movieService.getMovieById(id);
    }

    @PutMapping("/{id}")
    public MovieResponseDTO updateMovie(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequestDTO dto) {

        return movieService.updateMovie(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id) {

        movieService.deleteMovie(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page")
    public Page<MovieResponseDTO> getMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return movieService.getMovies(pageable);
    }

    @GetMapping("/genre")
    public List<MovieResponseDTO> getMoviesByGenre(
            @RequestParam String genre) {

        return movieService.getMoviesByGenre(genre);
    }

    @GetMapping("/search")
    public List<MovieResponseDTO> searchMoviesByTitle(
            @RequestParam String keyword) {

        return movieService.searchMoviesByTitle(keyword);
    }

    @GetMapping("/rating")
    public List<MovieResponseDTO> getMoviesByMinimumRating(
            @RequestParam Double minRating) {

        return movieService.getMoviesByMinimumRating(minRating);
    }

    @GetMapping("/released-after")
    public List<MovieResponseDTO> getMoviesReleasedAfter(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return movieService.getMoviesReleasedAfter(date);
    }
}