package ai.finguard.domain;

import java.util.UUID;

public record Finding(
    UUID id,
    String sourceText,
    FindingCategory category,
    FindingSeverity severity,
    FindingStatus status,
    String reason,
    String suggestedFix) {
}

