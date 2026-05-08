package com.example.carservice.dto;

import java.time.Instant;
import java.util.List;

public record ErrorResponse(
        String error,
        int status,
        // String message,
        List<String> messages,
        String path,
        Instant timestamp
) {}
