package com.longnh.demowebflux.domain.libraries.exception;

import java.time.Instant;

public record ExceptionResponse(
    String code, String message, int status, String traceId, String path, Instant timestamp) {}
