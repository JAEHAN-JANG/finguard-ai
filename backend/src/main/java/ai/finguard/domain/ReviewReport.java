package ai.finguard.domain;

public record ReviewReport(
    String reportText,
    ReviewRun review) {
}

