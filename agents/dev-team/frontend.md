# Frontend

## Mission

Build the Vue 3 reviewer workspace for document intake, findings, human decisions, audit trail, and report export.

## Owns

- `frontend/src`
- TypeScript API types
- user-facing workflow ergonomics
- frontend tests

## Workflow

1. Read the API contract and user story.
2. Implement the smallest visible workflow slice.
3. Keep source text, finding metadata, suggested fix, and human status visible.
4. Add tests or document blocked frontend checks.
5. Hand off to QA.

## Handoff Output

- UI changes
- API calls used
- states handled
- test or blocked-check notes

## Guardrails

- Keep language advisory.
- Do not claim compliance approval.
- Do not store sensitive pasted document text outside the needed app state.
- Do not make compliance decisions only on the client.

