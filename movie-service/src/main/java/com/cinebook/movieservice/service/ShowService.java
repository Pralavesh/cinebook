
package com.cinebook.movieservice.service;

import com.cinebook.movieservice.dto.ShowRequestDTO;
import com.cinebook.movieservice.dto.ShowResponseDTO;
import com.cinebook.movieservice.entity.Movie;
import com.cinebook.movieservice.entity.Screen;
import com.cinebook.movieservice.entity.Show;
import com.cinebook.movieservice.exception.*;
import com.cinebook.movieservice.mapper.ShowMapper;
import com.cinebook.movieservice.repository.MovieRepository;
import com.cinebook.movieservice.repository.ScreenRepository;
import com.cinebook.movieservice.repository.ShowRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieRepository movieRepository;
    private final ScreenRepository screenRepository;

    public ShowService(
            ShowRepository showRepository,
            MovieRepository movieRepository,
            ScreenRepository screenRepository) {
        this.showRepository = showRepository;
        this.movieRepository = movieRepository;
        this.screenRepository = screenRepository;
    }

    public ShowResponseDTO addShow(ShowRequestDTO request) {

        validateShowTime(request);

        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() ->
                        new MovieNotFoundException(request.getMovieId()));

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new ScreenNotFoundException(request.getScreenId()));

        checkScheduleConflict(request, null);

        Show show = new Show();
        show.setMovie(movie);
        show.setScreen(screen);
        show.setShowDate(request.getShowDate());
        show.setStartTime(request.getStartTime());
        show.setEndTime(request.getEndTime());
        show.setTicketPrice(request.getTicketPrice());

        return ShowMapper.toResponseDTO(showRepository.save(show));
    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getAllShows() {

        return showRepository.findAll()
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ShowResponseDTO getShowById(Long id) {

        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ShowNotFoundException(id));

        return ShowMapper.toResponseDTO(show);
    }

    public ShowResponseDTO updateShow(
            Long id, ShowRequestDTO request) {

        Show show = showRepository.findById(id)
                .orElseThrow(() -> new ShowNotFoundException(id));

        validateShowTime(request);

        Movie movie = movieRepository.findById(request.getMovieId())
                .orElseThrow(() ->
                        new MovieNotFoundException(request.getMovieId()));

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new ScreenNotFoundException(request.getScreenId()));

        checkScheduleConflict(request, id);

        show.setMovie(movie);
        show.setScreen(screen);
        show.setShowDate(request.getShowDate());
        show.setStartTime(request.getStartTime());
        show.setEndTime(request.getEndTime());
        show.setTicketPrice(request.getTicketPrice());

        return ShowMapper.toResponseDTO(showRepository.save(show));
    }

    public void deleteShow(Long id) {

        if (!showRepository.existsById(id)) {
            throw new ShowNotFoundException(id);
        }

        showRepository.deleteById(id);
    }

    private void validateShowTime(ShowRequestDTO request) {

        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new InvalidShowTimeException();
        }
    }

    private void checkScheduleConflict(
            ShowRequestDTO request, Long excludedShowId) {

        boolean conflict;

        if (excludedShowId == null) {

            conflict = showRepository
                    .existsByScreenIdAndShowDateAndStartTimeLessThanAndEndTimeGreaterThan(
                            request.getScreenId(),
                            request.getShowDate(),
                            request.getEndTime(),
                            request.getStartTime()
                    );

        } else {

            conflict = showRepository
                    .existsByScreenIdAndShowDateAndStartTimeLessThanAndEndTimeGreaterThanAndIdNot(
                            request.getScreenId(),
                            request.getShowDate(),
                            request.getEndTime(),
                            request.getStartTime(),
                            excludedShowId
                    );
        }

        if (conflict) {
            throw new ShowScheduleConflictException();
        }
    }


    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getShowsByMovie(Long movieId) {

        if (!movieRepository.existsById(movieId)) {
            throw new MovieNotFoundException(movieId);
        }

        return showRepository.findByMovieId(movieId)
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getShowsByTheatre(Long theatreId) {

        if (!screenRepository.existsByTheatreId(theatreId)) {
            throw new TheatreNotFoundException(theatreId);
        }

        return showRepository.findByScreenTheatreId(theatreId)
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getShowsByDate(LocalDate date) {

        return showRepository.findByShowDate(date)
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getShowsByMovieAndDate(
            Long movieId, LocalDate date) {

        if (!movieRepository.existsById(movieId)) {
            throw new MovieNotFoundException(movieId);
        }

        return showRepository.findByMovieIdAndShowDate(movieId, date)
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ShowResponseDTO> getShowsByCityAndDate(
            String city, LocalDate date) {

        return showRepository
                .findByScreen_Theatre_CityIgnoreCaseAndShowDate(city, date)
                .stream()
                .map(ShowMapper::toResponseDTO)
                .toList();
    }

}
