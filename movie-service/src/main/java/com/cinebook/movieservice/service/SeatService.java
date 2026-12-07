
package com.cinebook.movieservice.service;

import com.cinebook.movieservice.dto.*;
import com.cinebook.movieservice.entity.*;
import com.cinebook.movieservice.exception.*;
import com.cinebook.movieservice.mapper.SeatMapper;
import com.cinebook.movieservice.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(
            SeatRepository seatRepository,
            ScreenRepository screenRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    public SeatResponseDTO addSeat(SeatRequestDTO request) {

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new ScreenNotFoundException(request.getScreenId()));

        Seat seat = new Seat();
        seat.setSeatNumber(request.getSeatNumber());
        seat.setSeatType(request.getSeatType());
        seat.setScreen(screen);

        return SeatMapper.toResponseDTO(seatRepository.save(seat));
    }

    @Transactional(readOnly = true)
    public List<SeatResponseDTO> getAllSeats() {
        return seatRepository.findAll()
                .stream()
                .map(SeatMapper::toResponseDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public SeatResponseDTO getSeatById(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new SeatNotFoundException(id));

        return SeatMapper.toResponseDTO(seat);
    }

    @Transactional(readOnly = true)
    public List<SeatResponseDTO> getSeatsByScreen(Long screenId) {

        if (!screenRepository.existsById(screenId)) {
            throw new ScreenNotFoundException(screenId);
        }

        return seatRepository.findByScreenId(screenId)
                .stream()
                .map(SeatMapper::toResponseDTO)
                .toList();
    }

    public SeatResponseDTO updateSeat(Long id, SeatRequestDTO request) {

        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new SeatNotFoundException(id));

        Screen screen = screenRepository.findById(request.getScreenId())
                .orElseThrow(() ->
                        new ScreenNotFoundException(request.getScreenId()));

        seat.setSeatNumber(request.getSeatNumber());
        seat.setSeatType(request.getSeatType());
        seat.setScreen(screen);

        return SeatMapper.toResponseDTO(seatRepository.save(seat));
    }

    public void deleteSeat(Long id) {

        if (!seatRepository.existsById(id)) {
            throw new SeatNotFoundException(id);
        }

        seatRepository.deleteById(id);
    }
}
