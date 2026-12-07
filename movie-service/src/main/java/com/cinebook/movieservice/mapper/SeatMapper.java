
package com.cinebook.movieservice.mapper;

import com.cinebook.movieservice.dto.SeatResponseDTO;
import com.cinebook.movieservice.entity.Seat;

public class SeatMapper {

    public static SeatResponseDTO toResponseDTO(Seat seat) {

        SeatResponseDTO dto = new SeatResponseDTO();

        dto.setId(seat.getId());
        dto.setSeatNumber(seat.getSeatNumber());
        dto.setSeatType(seat.getSeatType());
        dto.setScreenId(seat.getScreen().getId());
        dto.setScreenName(seat.getScreen().getScreenName());

        return dto;
    }
}
