# Architecture

## MVP Stack

- Frontend: Vue 3 with TypeScript and Vite.
- Styling: Tailwind CSS.
- Backend: Spring Framework with Spring Boot 3 and Java 17.
- Database: H2 for local development, PostgreSQL for production once installed or provisioned.
- Persistence: Spring Data JPA.
- Auth: Spring Security with a simple reviewer identity first, then OAuth/OIDC when the workflow is stable.
- AI layer: Codex-assisted local mock during early development, then OpenAI API with server-side structured output validation.
- Testing: JUnit for backend unit tests, Vitest for frontend unit tests, Playwright for E2E.
- CI/CD: GitHub Actions.
- Deployment: Containerized Spring API plus static Vue build, or separate API hosting and static frontend hosting.

## Core Modules

- `documents`: stores uploaded or pasted review text.
- `review_runs`: one AI review execution against a document.
- `findings`: individual risk findings.
- `audit_events`: immutable log of user and agent actions.
- `reports`: generated review summaries.

## Initial Implementation Shape

- `backend/`: Spring Boot REST API.
- `frontend/`: Vue 3 review workspace.
- Local development can start without PostgreSQL by using H2.
- PostgreSQL is enabled through the `postgres` Spring profile with `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`.
- `agents/product-domain/`: Product-internal AI agent prompts and contracts.
- `agents/dev-workflow/`: Development workflow agent instructions for Codex-assisted implementation.

## Agent Flow

```mermaid
flowchart LR
  A["Document input"] --> B["Privacy Agent"]
  A --> C["Risk Agent"]
  A --> D["Policy Agent"]
  B --> E["Finding Normalizer"]
  C --> E
  D --> E
  E --> F["Reviewer Agent"]
  F --> G["Human review"]
  G --> H["Audit report"]
```

## Data Principles

- Store source text and findings separately.
- Never overwrite audit events.
- Keep AI output structured.
- Require human status changes for resolution.
- Treat all uploaded content as sensitive.
