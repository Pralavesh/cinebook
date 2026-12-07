
package com.cinebook.bookingservice.client.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatDetailsResponse {

    private Long id;
    private String seatNumber;
    private String seatType;
    private Long screenId;
    private String screenName;

    // Getters and setters
}
