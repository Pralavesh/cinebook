
package com.cinebook.bookingservice.dto;

public class SeatLockResponseDTO {

    private Long showId;
    private Long seatId;
    private Long userId;
    private boolean locked;
    private String message;

    public SeatLockResponseDTO(Long showId, Long seatId,
                               Long userId, boolean locked,
                               String message) {
        this.showId = showId;
        this.seatId = seatId;
        this.userId = userId;
        this.locked = locked;
        this.message = message;
    }

    public Long getShowId() {
        return showId;
    }

    public Long getSeatId() {
        return seatId;
    }

    public Long getUserId() {
        return userId;
    }

    public boolean isLocked() {
        return locked;
    }

    public String getMessage() {
        return message;
    }
}
