
package com.cinebook.movieservice.dto;

import com.cinebook.movieservice.entity.SeatType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class SeatResponseDTO {

    private Long id;
    private String seatNumber;
    private SeatType seatType;
    private Long screenId;
    private String screenName;

    // Generate getters and setters
}
