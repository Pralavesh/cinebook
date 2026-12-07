
package com.cinebook.bookingservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class UserServiceClient {

    private final RestClient restClient;

    public UserServiceClient(
            RestClient.Builder builder,
            @Value("${services.user.base-url}") String userServiceUrl) {

        this.restClient = builder
                .baseUrl(userServiceUrl)
                .build();
    }

    public void validateUser(Long userId) {

        restClient.get()
                .uri("/api/users/{id}", userId)
                .retrieve()
                .toBodilessEntity();
    }
}
