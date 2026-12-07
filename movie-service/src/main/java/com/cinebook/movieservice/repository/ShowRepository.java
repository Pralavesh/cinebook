
package com.cinebook.movieservice.repository;

import com.cinebook.movieservice.entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show, Long> {

    boolean existsByScreenIdAndShowDateAndStartTimeLessThanAndEndTimeGreaterThan(
            Long screenId,
            LocalDate showDate,
            java.time.LocalTime requestedEndTime,
            java.time.LocalTime requestedStartTime
    );

    boolean existsByScreenIdAndShowDateAndStartTimeLessThanAndEndTimeGreaterThanAndIdNot(
            Long screenId,
            LocalDate showDate,
            java.time.LocalTime requestedEndTime,
            java.time.LocalTime requestedStartTime,
            Long showId
    );

    // Find shows by movie
    List<Show> findByMovieId(Long movieId);

    // Find shows by theatre
    List<Show> findByScreenTheatreId(Long theatreId);

    // Find shows by date
    List<Show> findByShowDate(LocalDate showDate);

    // Find shows by movie and date
    List<Show> findByMovieIdAndShowDate(
            Long movieId,
            LocalDate showDate
    );

    // Find shows by city and date
    List<Show> findByScreen_Theatre_CityIgnoreCaseAndShowDate(
            String city,
            LocalDate showDate
    );

}
