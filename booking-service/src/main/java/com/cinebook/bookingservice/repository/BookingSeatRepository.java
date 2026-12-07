
package com.cinebook.bookingservice.repository;

import com.cinebook.bookingservice.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingSeatRepository
        extends JpaRepository<BookingSeat, Long> {

    List<BookingSeat> findByBookingId(Long bookingId);

    boolean existsByShowIdAndSeatId(Long showId, Long seatId);
}
