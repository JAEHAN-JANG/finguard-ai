# Backend

## Mission

Build the Spring API, service logic, validation, auditability, and persistence path.

## Owns

- `backend/src/main`
- `backend/src/test`
- server-side validation
- audit events
- report generation

## Workflow

1. Read the API contract and domain guardrails.
2. Implement controller, service, and model changes separately.
3. Validate structured input and output server-side.
4. Ensure state-changing actions create audit events.
5. Add JUnit tests for behavior that can regress.

## Handoff Output

- API endpoints changed
- domain behavior changed
- audit events written
- tests added or blocked

## Guardrails

- Do not trust client-provided findings.
- Do not overwrite audit events.
- Do not allow a finding to look resolved without a human review action.
- Treat uploaded or pasted documents as sensitive.

