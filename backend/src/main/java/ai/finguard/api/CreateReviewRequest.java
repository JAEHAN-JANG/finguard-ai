package ai.finguard.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateReviewRequest(
    @NotBlank @Size(max = 160) String title,
    @NotBlank @Size(max = 20000) String text) {
}

