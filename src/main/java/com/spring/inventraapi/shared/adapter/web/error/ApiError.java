package com.spring.inventraapi.shared.adapter.web.error;

import java.time.Instant;
import java.util.List;

public record ApiError(
        String code,
        String message,
        Instant timestamp,
        String path,
        List<FieldViolation> fieldErrors
) {

    public static ApiError of(String code, String message, String path) {
        return new ApiError(code, message, Instant.now(), path, List.of());
    }

    public static ApiError of(String code, String message, String path, List<FieldViolation> fieldErrors) {
        return new ApiError(code, message, Instant.now(), path, fieldErrors);
    }
}
