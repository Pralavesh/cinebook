package com.cinebook.movieservice.repository;

import com.cinebook.movieservice.entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {

    List<Screen> findByTheatreId(Long theatreId);

    boolean existsByTheatreId(Long theatreId);

}