package ai.finguard.api;

import java.time.Instant;

public record ApiErrorResponse(
    Instant occurredAt,
    int status,
    String error,
    String message,
    String path) {
}

