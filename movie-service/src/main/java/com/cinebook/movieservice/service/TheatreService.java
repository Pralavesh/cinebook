package com.cinebook.movieservice.service;

import com.cinebook.movieservice.entity.Theatre;
import com.cinebook.movieservice.repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TheatreService {

    private final TheatreRepository theatreRepository;

    public TheatreService(TheatreRepository theatreRepository) {
        this.theatreRepository = theatreRepository;
    }

    public Theatre addTheatre(Theatre theatre) {
        return theatreRepository.save(theatre);
    }

    public List<Theatre> getAllTheatres() {
        return theatreRepository.findAll();
    }

    public Theatre getTheatreById(Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Theatre not found with id: " + id));
    }

    public Theatre updateTheatre(Long id, Theatre updatedTheatre) {

        Theatre theatre = getTheatreById(id);

        theatre.setName(updatedTheatre.getName());
        theatre.setCity(updatedTheatre.getCity());
        theatre.setAddress(updatedTheatre.getAddress());
        theatre.setActive(updatedTheatre.getActive());

        return theatreRepository.save(theatre);
    }

    public void deleteTheatre(Long id) {

        if (!theatreRepository.existsById(id)) {
            throw new RuntimeException("Theatre not found with id: " + id);
        }

        theatreRepository.deleteById(id);
    }
}