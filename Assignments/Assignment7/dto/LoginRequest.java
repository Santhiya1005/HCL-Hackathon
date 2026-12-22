package com.example.security.dto;

public record LoginRequest(
        String username,
        String password
) {}
