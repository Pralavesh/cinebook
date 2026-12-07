package com.cinebook.movieservice.mapper;

import com.cinebook.movieservice.dto.ScreenResponseDTO;
import com.cinebook.movieservice.entity.Screen;

public class ScreenMapper {

    public static ScreenResponseDTO toResponseDTO(Screen screen) {

        ScreenResponseDTO dto = new ScreenResponseDTO();

        dto.setId(screen.getId());
        dto.setScreenName(screen.getScreenName());
        dto.setScreenType(screen.getScreenType());
        dto.setTotalSeats(screen.getTotalSeats());
        dto.setTheatreId(screen.getTheatre().getId());
        dto.setTheatreName(screen.getTheatre().getName());

        return dto;
    }
}