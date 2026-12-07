
package com.cinebook.bookingservice.dto;

import com.cinebook.bookingservice.entity.BookingStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class BookingResponseDTO {

    private Long id;
    private String bookingReference;
    private Long userId;
    private Long showId;
    private List<Long> seatIds;
    private BigDecimal totalAmount;
    private BookingStatus status;
    private LocalDateTime createdAt;

    // Getters and setters
}
