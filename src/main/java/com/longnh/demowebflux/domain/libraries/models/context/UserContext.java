package com.longnh.demowebflux.domain.libraries.models.context;

public record UserContext(
    String userId, String email, String phoneNumber, String name, String role, String status) {}
