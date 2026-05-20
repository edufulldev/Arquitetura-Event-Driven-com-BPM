package edu.dev.rest_camunda.dto.request;

public record LoginRequest(
        String email,
        String password
) {
}
