package ai.finguard.service;

import static org.assertj.core.api.Assertions.assertThat;

import ai.finguard.domain.FindingStatus;
import ai.finguard.domain.ReviewReport;
import ai.finguard.domain.ReviewRun;
import org.junit.jupiter.api.Test;

class ReviewServiceTest {
  private final ReviewService reviewService = new ReviewService();

  @Test
  void createsStructuredFindingsWithSourceText() {
    ReviewRun review = reviewService.createReview(
        "Loan campaign",
        "Approval is guaranteed for a limited time. Account number should not appear here.");

    assertThat(review.findings()).isNotEmpty();
    assertThat(review.findings()).allSatisfy(finding -> {
      assertThat(finding.sourceText()).isNotBlank();
      assertThat(finding.reason()).isNotBlank();
      assertThat(finding.suggestedFix()).isNotBlank();
    });
  }

  @Test
  void statusChangesCreateAuditEvents() {
    ReviewRun review = reviewService.createReview("Disclosure draft", "This has a fee.");

    ReviewRun updated = reviewService.updateFindingStatus(
        review.id(),
        review.findings().get(0).id(),
        FindingStatus.ACCEPTED);

    assertThat(updated.findings().get(0).status()).isEqualTo(FindingStatus.ACCEPTED);
    assertThat(updated.auditEvents()).hasSize(review.auditEvents().size() + 1);
  }

  @Test
  void reportGenerationIncludesFindingsAndCreatesAuditEvent() {
    ReviewRun review = reviewService.createReview("Disclosure draft", "Approval is guaranteed.");

    ReviewReport report = reviewService.generateReport(review.id());

    assertThat(report.reportText()).contains("FinGuard AI Advisory Review Report");
    assertThat(report.reportText()).contains("Source text:");
    assertThat(report.reportText()).contains("Human review remains required");
    assertThat(report.review().auditEvents()).hasSize(review.auditEvents().size() + 1);
    assertThat(report.review().auditEvents().get(report.review().auditEvents().size() - 1).action())
        .isEqualTo("REPORT_GENERATED");
  }
}
