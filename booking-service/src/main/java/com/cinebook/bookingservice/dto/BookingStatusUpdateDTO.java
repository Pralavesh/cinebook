
package com.cinebook.bookingservice.dto;

import com.cinebook.bookingservice.entity.BookingStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingStatusUpdateDTO {

    @NotNull(message = "Booking status is required")
    private BookingStatus status;

    // Getters and setters
}
