package ai.finguard.api;

import ai.finguard.domain.FindingStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateFindingStatusRequest(@NotNull FindingStatus status) {
}

