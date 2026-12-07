
package com.cinebook.movieservice.mapper;

import com.cinebook.movieservice.dto.ShowResponseDTO;
import com.cinebook.movieservice.entity.Show;

public class ShowMapper {

    public static ShowResponseDTO toResponseDTO(Show show) {

        ShowResponseDTO dto = new ShowResponseDTO();

        dto.setId(show.getId());

        dto.setMovieId(show.getMovie().getId());
        dto.setMovieTitle(show.getMovie().getTitle());

        dto.setScreenId(show.getScreen().getId());
        dto.setScreenName(show.getScreen().getScreenName());

        dto.setShowDate(show.getShowDate());
        dto.setStartTime(show.getStartTime());
        dto.setEndTime(show.getEndTime());
        dto.setTicketPrice(show.getTicketPrice());

        return dto;
    }
}
