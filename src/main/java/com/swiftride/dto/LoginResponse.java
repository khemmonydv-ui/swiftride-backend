package com.swiftride.dto;

public record LoginResponse(
        LoginUser user
) {
    public record LoginUser(
            Long id,
            String name,
            String email,
            String role
    ) {}
}