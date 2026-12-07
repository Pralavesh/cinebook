
package com.cinebook.paymentservice.client;

import com.cinebook.paymentservice.client.dto.BookingDetailsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BookingServiceClient {

    private final RestClient restClient;

    public BookingServiceClient(
            RestClient.Builder builder,
            @Value("${services.booking.base-url}") String bookingServiceUrl) {

        this.restClient = builder
                .baseUrl(bookingServiceUrl)
                .build();
    }

    public BookingDetailsResponse getBooking(Long bookingId) {

        return restClient.get()
                .uri("/api/bookings/{id}", bookingId)
                .retrieve()
                .body(BookingDetailsResponse.class);
    }

    public void confirmBooking(Long bookingId) {

        restClient.patch()
                .uri("/api/bookings/{id}/confirm", bookingId)
                .retrieve()
                .toBodilessEntity();
    }

}
