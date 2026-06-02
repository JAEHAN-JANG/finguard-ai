export type FindingCategory =
  | "PRIVACY"
  | "MISLEADING_CLAIM"
  | "MISSING_DISCLOSURE"
  | "HIGH_PRESSURE_SALES"
  | "AUDITABILITY_GAP";

export type FindingSeverity = "LOW" | "MEDIUM" | "HIGH";
export type FindingStatus = "NEEDS_REVIEW" | "ACCEPTED" | "REJECTED" | "RESOLVED";

export interface Finding {
  id: string;
  sourceText: string;
  category: FindingCategory;
  severity: FindingSeverity;
  status: FindingStatus;
  reason: string;
  suggestedFix: string;
}

export interface AuditEvent {
  id: string;
  occurredAt: string;
  actor: string;
  action: string;
  detail: string;
}

export interface ReviewRun {
  id: string;
  documentTitle: string;
  documentText: string;
  status: "CREATED" | "READY_FOR_HUMAN_REVIEW";
  createdAt: string;
  findings: Finding[];
  auditEvents: AuditEvent[];
}

export interface ReviewReport {
  reportText: string;
  review: ReviewRun;
}
