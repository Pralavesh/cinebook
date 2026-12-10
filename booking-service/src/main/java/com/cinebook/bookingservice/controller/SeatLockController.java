
package com.cinebook.bookingservice.controller;

import com.cinebook.bookingservice.dto.SeatLockRequestDTO;
import com.cinebook.bookingservice.dto.SeatLockResponseDTO;
import com.cinebook.bookingservice.service.SeatLockService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/seat-locks")
public class SeatLockController {

    private final SeatLockService seatLockService;

    public SeatLockController(SeatLockService seatLockService) {
        this.seatLockService = seatLockService;
    }

    @PostMapping
    public ResponseEntity<SeatLockResponseDTO> lockSeat(
            @Valid @RequestBody SeatLockRequestDTO request) {

        boolean locked = seatLockService.lockSeat(
                request.getShowId(),
                request.getSeatId(),
                request.getUserId()
        );

        SeatLockResponseDTO response = new SeatLockResponseDTO(
                request.getShowId(),
                request.getSeatId(),
                request.getUserId(),
                locked,
                locked ? "Seat locked successfully"
                        : "Seat is already locked"
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping
    public ResponseEntity<SeatLockResponseDTO> unlockSeat(
            @Valid @RequestBody SeatLockRequestDTO request) {

        boolean unlocked = seatLockService.unlockSeat(
                request.getShowId(),
                request.getSeatId(),
                request.getUserId()
        );

        SeatLockResponseDTO response = new SeatLockResponseDTO(
                request.getShowId(),
                request.getSeatId(),
                request.getUserId(),
                !unlocked,
                unlocked ? "Seat lock released successfully"
                        : "Unable to release seat lock"
        );

        return ResponseEntity.ok(response);
    }
}
