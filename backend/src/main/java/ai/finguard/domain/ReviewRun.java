package ai.finguard.domain;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record ReviewRun(
    UUID id,
    String documentTitle,
    String documentText,
    ReviewStatus status,
    Instant createdAt,
    List<Finding> findings,
    List<AuditEvent> auditEvents) {
}

