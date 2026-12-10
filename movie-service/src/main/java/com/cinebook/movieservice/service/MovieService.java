package com.cinebook.movieservice.service;

import com.cinebook.movieservice.dto.MovieRequestDTO;
import com.cinebook.movieservice.dto.MovieResponseDTO;
import com.cinebook.movieservice.entity.Movie;
import com.cinebook.movieservice.exception.MovieNotFoundException;
import com.cinebook.movieservice.mapper.MovieMapper;
import com.cinebook.movieservice.repository.MovieRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.cache.annotation.Cacheable;

import java.time.LocalDate;
import java.util.List;


@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public MovieResponseDTO addMovie(MovieRequestDTO dto) {

        Movie movie = MovieMapper.toEntity(dto);

        Movie savedMovie = movieRepository.save(movie);

        return MovieMapper.toResponseDTO(savedMovie);
    }

    public List<MovieResponseDTO> getAllMovies() {

        return movieRepository.findAll()
                .stream()
                .map(MovieMapper::toResponseDTO)
                .toList();
    }

    @Cacheable(value = "movies", key = "#id")
    public MovieResponseDTO getMovieById(Long id) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));

        return MovieMapper.toResponseDTO(movie);
    }

    @CachePut(value = "movies", key = "#id")
    public MovieResponseDTO updateMovie(Long id, MovieRequestDTO dto) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(id));

        movie.setTitle(dto.getTitle());
        movie.setDescription(dto.getDescription());
        movie.setGenre(dto.getGenre());
        movie.setLanguage(dto.getLanguage());
        movie.setDurationMinutes(dto.getDurationMinutes());
        movie.setReleaseDate(dto.getReleaseDate());
        movie.setRating(dto.getRating());

        Movie updatedMovie = movieRepository.save(movie);

        return MovieMapper.toResponseDTO(updatedMovie);
    }

    @CacheEvict(value = "movies", key = "#id")
    public void deleteMovie(Long id) {

        if (!movieRepository.existsById(id)) {
            throw new MovieNotFoundException(id);
        }

        movieRepository.deleteById(id);
    }

    public Page<MovieResponseDTO> getMovies(Pageable pageable) {

        return movieRepository.findAll(pageable)
                .map(MovieMapper::toResponseDTO);
    }

    public List<MovieResponseDTO> getMoviesByGenre(String genre) {

        return movieRepository.findByGenreIgnoreCase(genre)
                .stream()
                .map(MovieMapper::toResponseDTO)
                .toList();
    }

    public List<MovieResponseDTO> searchMoviesByTitle(String keyword) {

        return movieRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(MovieMapper::toResponseDTO)
                .toList();
    }

    public List<MovieResponseDTO> getMoviesByMinimumRating(Double rating) {

        return movieRepository.findByRatingGreaterThanEqual(rating)
                .stream()
                .map(MovieMapper::toResponseDTO)
                .toList();
    }

    public List<MovieResponseDTO> getMoviesReleasedAfter(LocalDate date) {

        return movieRepository.findMoviesReleasedAfter(date)
                .stream()
                .map(MovieMapper::toResponseDTO)
                .toList();
    }
}