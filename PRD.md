# PRD - FinGuard AI

## Product Summary

FinGuard AI is a financial compliance review workspace. It helps teams inspect financial documents, marketing content, customer-facing scripts, and internal process notes before they are approved.

The product does not make legal decisions. It assists human reviewers by finding risky text, explaining why it may be risky, and producing an audit trail.

## Target Users

- Compliance analysts at banks, fintechs, lenders, insurers, and payment companies.
- Product managers preparing financial product copy.
- Customer support managers reviewing scripts.
- Internal audit teams checking whether AI-assisted reviews are traceable.

## Core Problem

Financial teams need to move faster, but review work is slow, repetitive, and audit-sensitive. AI can help, but only if every finding is explainable, reviewable, and logged.

## MVP Goal

Build a web app that lets a user submit a document, run compliance-oriented AI agents, view risk findings, edit suggested fixes, and export an audit report.

## In Scope

- Document input by paste or text upload.
- Review dashboard with highlighted findings.
- Risk categories:
  - Privacy and sensitive data exposure.
  - Misleading or unsupported claims.
  - Missing disclosure or unclear terms.
  - High-pressure sales language.
  - Auditability gaps.
- Agent-generated finding explanations.
- Human review status: `Needs Review`, `Accepted`, `Rejected`, `Resolved`.
- Exportable review report.
- Audit log for each review run.

## Out of Scope

- Real investment advice.
- Automated regulatory approval.
- Live bank account or payment integration.
- Real KYC or AML decisions.
- Production use with real customer PII before security hardening.

## Success Criteria

- A user can complete a review from document submission to report export.
- Every finding includes the source text, category, severity, explanation, and suggested fix.
- Human approval is required before a finding is marked resolved.
- The app can be deployed with CI checks.

