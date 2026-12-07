
package com.cinebook.movieservice.controller;

import com.cinebook.movieservice.dto.SeatRequestDTO;
import com.cinebook.movieservice.dto.SeatResponseDTO;
import com.cinebook.movieservice.service.SeatService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    @PostMapping
    public SeatResponseDTO addSeat(
            @Valid @RequestBody SeatRequestDTO request) {
        return seatService.addSeat(request);
    }

    @GetMapping
    public List<SeatResponseDTO> getAllSeats() {
        return seatService.getAllSeats();
    }

    @GetMapping("/{id}")
    public SeatResponseDTO getSeatById(@PathVariable Long id) {
        return seatService.getSeatById(id);
    }

    @GetMapping("/screen/{screenId}")
    public List<SeatResponseDTO> getSeatsByScreen(
            @PathVariable Long screenId) {
        return seatService.getSeatsByScreen(screenId);
    }

    @PutMapping("/{id}")
    public SeatResponseDTO updateSeat(
            @PathVariable Long id,
            @Valid @RequestBody SeatRequestDTO request) {
        return seatService.updateSeat(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeat(@PathVariable Long id) {
        seatService.deleteSeat(id);
        return ResponseEntity.noContent().build();
    }
}
