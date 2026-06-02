package ai.finguard.domain;

import java.time.Instant;
import java.util.UUID;

public record AuditEvent(
    UUID id,
    Instant occurredAt,
    String actor,
    String action,
    String detail) {
}

