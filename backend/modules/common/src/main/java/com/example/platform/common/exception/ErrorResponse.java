package com.example.platform.common.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String message,
        String code,
        Instant timestamp,
        String path,
        List<FieldError> fieldErrors
) {
    public ErrorResponse(String message, String code, String path) {
        this(message, code, Instant.now(), path, null);
    }

    public ErrorResponse(String message, String code, String path, List<FieldError> fieldErrors) {
        this(message, code, Instant.now(), path, fieldErrors);
    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record FieldError(
            String field,
            String message,
            Object rejectedValue
    ) {}
}

