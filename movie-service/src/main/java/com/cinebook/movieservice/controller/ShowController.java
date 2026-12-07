
package com.cinebook.movieservice.controller;

import com.cinebook.movieservice.dto.ShowRequestDTO;
import com.cinebook.movieservice.dto.ShowResponseDTO;
import com.cinebook.movieservice.service.ShowService;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
public class ShowController {

    private final ShowService showService;

    public ShowController(ShowService showService) {
        this.showService = showService;
    }

    @PostMapping
    public ShowResponseDTO addShow(
            @Valid @RequestBody ShowRequestDTO request) {
        return showService.addShow(request);
    }

    @GetMapping
    public List<ShowResponseDTO> getAllShows() {
        return showService.getAllShows();
    }

    @GetMapping("/{id}")
    public ShowResponseDTO getShowById(@PathVariable Long id) {
        return showService.getShowById(id);
    }

    @PutMapping("/{id}")
    public ShowResponseDTO updateShow(
            @PathVariable Long id,
            @Valid @RequestBody ShowRequestDTO request) {
        return showService.updateShow(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShow(@PathVariable Long id) {
        showService.deleteShow(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/movie/{movieId}")
    public List<ShowResponseDTO> getShowsByMovie(
            @PathVariable Long movieId) {
        return showService.getShowsByMovie(movieId);
    }

    @GetMapping("/theatre/{theatreId}")
    public List<ShowResponseDTO> getShowsByTheatre(
            @PathVariable Long theatreId) {
        return showService.getShowsByTheatre(theatreId);
    }

    @GetMapping("/date/{date}")
    public List<ShowResponseDTO> getShowsByDate(
            @PathVariable
            @org.springframework.format.annotation.DateTimeFormat(
                    iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE
            )
            LocalDate date) {
        return showService.getShowsByDate(date);
    }

    @GetMapping("/movie/{movieId}/date/{date}")
    public List<ShowResponseDTO> getShowsByMovieAndDate(
            @PathVariable Long movieId,
            @PathVariable LocalDate date) {
        return showService.getShowsByMovieAndDate(movieId, date);
    }

    @GetMapping("/city/{city}/date/{date}")
    public List<ShowResponseDTO> getShowsByCityAndDate(
            @PathVariable String city,
            @PathVariable LocalDate date) {
        return showService.getShowsByCityAndDate(city, date);
    }

}
