package com.evans.employee_api.model;

public record LoginRequest(
    String username,
    String password
) {
}
