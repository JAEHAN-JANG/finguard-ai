package ai.finguard.api;

import ai.finguard.domain.ReviewReport;
import ai.finguard.domain.ReviewRun;
import ai.finguard.service.ReviewService;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
  private final ReviewService reviewService;

  public ReviewController(ReviewService reviewService) {
    this.reviewService = reviewService;
  }

  @PostMapping
  ReviewRun createReview(@Valid @RequestBody CreateReviewRequest request) {
    return reviewService.createReview(request.title(), request.text());
  }

  @GetMapping("/{reviewId}")
  ReviewRun getReview(@PathVariable UUID reviewId) {
    return reviewService.getReview(reviewId);
  }

  @PatchMapping("/{reviewId}/findings/{findingId}/status")
  ReviewRun updateFindingStatus(
      @PathVariable UUID reviewId,
      @PathVariable UUID findingId,
      @Valid @RequestBody UpdateFindingStatusRequest request) {
    return reviewService.updateFindingStatus(reviewId, findingId, request.status());
  }

  @GetMapping("/{reviewId}/report")
  ReviewReport getReport(@PathVariable UUID reviewId) {
    return reviewService.generateReport(reviewId);
  }
}
