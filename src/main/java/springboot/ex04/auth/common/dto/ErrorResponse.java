package springboot.ex04.auth.common.dto;

import java.time.Instant;

public record ErrorResponse(
    Instant timestamp,
    int status,
    String error,
    String path
) {
}

