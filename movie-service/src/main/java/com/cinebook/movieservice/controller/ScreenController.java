package com.cinebook.movieservice.controller;

import com.cinebook.movieservice.dto.ScreenRequestDTO;
import com.cinebook.movieservice.dto.ScreenResponseDTO;
import com.cinebook.movieservice.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping
    public ScreenResponseDTO addScreen(
            @Valid @RequestBody ScreenRequestDTO dto) {

        return screenService.addScreen(dto);
    }

    @GetMapping
    public List<ScreenResponseDTO> getAllScreens() {
        return screenService.getAllScreens();
    }

    @GetMapping("/{id}")
    public ScreenResponseDTO getScreenById(@PathVariable Long id) {
        return screenService.getScreenById(id);
    }

    @GetMapping("/theatre/{theatreId}")
    public List<ScreenResponseDTO> getScreensByTheatre(
            @PathVariable Long theatreId) {

        return screenService.getScreensByTheatre(theatreId);
    }

    @PutMapping("/{id}")
    public ScreenResponseDTO updateScreen(
            @PathVariable Long id,
            @Valid @RequestBody ScreenRequestDTO dto) {

        return screenService.updateScreen(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteScreen(@PathVariable Long id) {

        screenService.deleteScreen(id);

        return ResponseEntity.noContent().build();
    }
}