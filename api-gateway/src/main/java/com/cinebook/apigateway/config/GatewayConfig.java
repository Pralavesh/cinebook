package com.cinebook.apigateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                .route("movie-service", r -> r
                        .path("/api/movies/**", "/api/theatres/**",
                                "/api/screens/**", "/api/seats/**",
                                "/api/shows/**")
                        .uri("lb://MOVIE-SERVICE"))

                .route("user-service", r -> r
                        .path("/api/users/**")
                        .uri("lb://USER-SERVICE"))

                .route("booking-service", r -> r
                        .path("/api/bookings/**")
                        .uri("lb://BOOKING-SERVICE"))

                .route("payment-service", r -> r
                        .path("/api/payments/**")
                        .uri("lb://PAYMENT-SERVICE"))

                .build();
    }
}