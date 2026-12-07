package com.cinebook.movieservice.service;

import com.cinebook.movieservice.dto.ScreenRequestDTO;
import com.cinebook.movieservice.dto.ScreenResponseDTO;
import com.cinebook.movieservice.entity.Screen;
import com.cinebook.movieservice.entity.Theatre;
import com.cinebook.movieservice.exception.ScreenNotFoundException;
import com.cinebook.movieservice.exception.TheatreNotFoundException;
import com.cinebook.movieservice.mapper.ScreenMapper;
import com.cinebook.movieservice.repository.ScreenRepository;
import com.cinebook.movieservice.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreRepository theatreRepository;

    public ScreenService(
            ScreenRepository screenRepository,
            TheatreRepository theatreRepository) {

        this.screenRepository = screenRepository;
        this.theatreRepository = theatreRepository;
    }

    public ScreenResponseDTO addScreen(ScreenRequestDTO dto) {

        Theatre theatre = theatreRepository.findById(dto.getTheatreId())
                .orElseThrow(() ->
                        new TheatreNotFoundException(dto.getTheatreId()));

        Screen screen = new Screen();

        screen.setScreenName(dto.getScreenName());
        screen.setScreenType(dto.getScreenType());
        screen.setTotalSeats(dto.getTotalSeats());
        screen.setTheatre(theatre);

        Screen savedScreen = screenRepository.save(screen);

        return ScreenMapper.toResponseDTO(savedScreen);
    }

    public List<ScreenResponseDTO> getAllScreens() {

        return screenRepository.findAll()
                .stream()
                .map(ScreenMapper::toResponseDTO)
                .toList();
    }

    public ScreenResponseDTO getScreenById(Long id) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new ScreenNotFoundException(id));

        return ScreenMapper.toResponseDTO(screen);
    }

    public List<ScreenResponseDTO> getScreensByTheatre(Long theatreId) {

        if (!theatreRepository.existsById(theatreId)) {
            throw new TheatreNotFoundException(theatreId);
        }

        return screenRepository.findByTheatreId(theatreId)
                .stream()
                .map(ScreenMapper::toResponseDTO)
                .toList();
    }

    public ScreenResponseDTO updateScreen(
            Long id, ScreenRequestDTO dto) {

        Screen screen = screenRepository.findById(id)
                .orElseThrow(() -> new ScreenNotFoundException(id));

        Theatre theatre = theatreRepository.findById(dto.getTheatreId())
                .orElseThrow(() ->
                        new TheatreNotFoundException(dto.getTheatreId()));

        screen.setScreenName(dto.getScreenName());
        screen.setScreenType(dto.getScreenType());
        screen.setTotalSeats(dto.getTotalSeats());
        screen.setTheatre(theatre);

        Screen updatedScreen = screenRepository.save(screen);

        return ScreenMapper.toResponseDTO(updatedScreen);
    }

    public void deleteScreen(Long id) {

        if (!screenRepository.existsById(id)) {
            throw new ScreenNotFoundException(id);
        }

        screenRepository.deleteById(id);
    }
}