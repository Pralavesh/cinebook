package com.cinebook.paymentservice.client;

import com.cinebook.paymentservice.client.dto.BookingDetailsResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "booking-service")
public interface BookingServiceClient {

    @GetMapping("/api/bookings/{id}")
    BookingDetailsResponse getBooking(@PathVariable("id") Long bookingId);

    @PatchMapping("/api/bookings/{id}/confirm")
    void confirmBooking(@PathVariable("id") Long bookingId);

    @DeleteMapping("/api/bookings/{id}")
    void cancelBooking(@PathVariable("id") Long bookingId);
}