import type { FindingStatus, ReviewReport, ReviewRun } from "../types/review";

export async function createReview(title: string, text: string): Promise<ReviewRun> {
  const response = await fetch("/api/reviews", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ title, text })
  });
  return parseResponse(response);
}

export async function updateFindingStatus(
  reviewId: string,
  findingId: string,
  status: FindingStatus
): Promise<ReviewRun> {
  const response = await fetch(`/api/reviews/${reviewId}/findings/${findingId}/status`, {
    method: "PATCH",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ status })
  });
  return parseResponse(response);
}

export async function generateReport(reviewId: string): Promise<ReviewReport> {
  const response = await fetch(`/api/reviews/${reviewId}/report`);
  return parseResponse(response);
}

async function parseResponse<T>(response: Response): Promise<T> {
  if (!response.ok) {
    throw new Error(`Request failed with ${response.status}`);
  }
  return response.json() as Promise<T>;
}
