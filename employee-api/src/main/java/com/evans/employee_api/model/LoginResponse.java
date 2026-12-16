package com.evans.employee_api.model;

public record LoginResponse(
    String token,
    String role
) {
}
