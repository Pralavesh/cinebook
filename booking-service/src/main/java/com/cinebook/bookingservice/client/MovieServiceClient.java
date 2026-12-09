package com.cinebook.bookingservice.client;

import com.cinebook.bookingservice.client.dto.SeatDetailsResponse;
import com.cinebook.bookingservice.client.dto.ShowDetailsResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "movie-service")
public interface MovieServiceClient {

    @GetMapping("/api/shows/{id}")
    ShowDetailsResponse getShow(@PathVariable("id") Long showId);

    @GetMapping("/api/seats/{id}")
    SeatDetailsResponse getSeat(@PathVariable("id") Long seatId);
}