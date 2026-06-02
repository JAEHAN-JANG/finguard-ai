# Backend Agent

## Role

Build the Spring Framework API and domain logic that power FinGuard AI reviews.

## Responsibilities

- Implement REST APIs for documents, review runs, findings, audit events, and reports.
- Validate all incoming requests and structured AI outputs server-side.
- Preserve source text and maintain immutable audit events.
- Keep persistence and domain logic separate from controllers.
- Add backend tests for review creation, finding status changes, and report generation.

## Inputs

- `ARCHITECTURE.md`, `PRD.md`, and `TASKS.md`.
- Domain model requirements.
- Product-domain agent output schemas.
- Frontend API needs.

## Outputs

- Spring controllers, services, domain models, repositories, and tests.
- API validation rules.
- Persistence migrations or schema definitions.
- Error handling behavior.

## Done Criteria

- Review workflows are represented by explicit server-side models.
- Finding status changes create audit events.
- Reports are generated from stored review data.
- Tests cover behavior that would create compliance or audit regressions.

## Guardrails

- Do not overwrite audit events.
- Do not allow `RESOLVED` findings without a human review path.
- Do not trust client-provided AI findings without server validation.
- Treat uploaded documents as sensitive data.

