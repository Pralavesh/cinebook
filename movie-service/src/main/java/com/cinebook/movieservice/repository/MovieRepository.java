package com.cinebook.movieservice.repository;

import com.cinebook.movieservice.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    List<Movie> findByGenreIgnoreCase(String genre);

    List<Movie> findByTitleContainingIgnoreCase(String keyword);

    List<Movie> findByRatingGreaterThanEqual(Double rating);

    @Query("SELECT m FROM Movie m WHERE m.releaseDate >= :date")
    List<Movie> findMoviesReleasedAfter(
            @Param("date") LocalDate date);
}