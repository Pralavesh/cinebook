
package com.cinebook.bookingservice.client;

import com.cinebook.bookingservice.client.dto.SeatDetailsResponse;
import com.cinebook.bookingservice.client.dto.ShowDetailsResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class MovieServiceClient {

    private final RestClient restClient;

    public MovieServiceClient(
            RestClient.Builder builder,
            @Value("${services.movie.base-url}") String movieServiceUrl) {

        this.restClient = builder
                .baseUrl(movieServiceUrl)
                .build();
    }

    public ShowDetailsResponse getShow(Long showId) {

        return restClient.get()
                .uri("/api/shows/{id}", showId)
                .retrieve()
                .body(ShowDetailsResponse.class);
    }

    public SeatDetailsResponse getSeat(Long seatId) {

        return restClient.get()
                .uri("/api/seats/{id}", seatId)
                .retrieve()
                .body(SeatDetailsResponse.class);
    }
}
