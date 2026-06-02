# FinGuard AI

AI-assisted compliance review platform for financial documents, scripts, and operational workflows.

FinGuard AI starts as a small MVP: upload or paste a financial document, run specialized review agents, highlight risky passages, and generate an audit-ready review report.

## Chosen Stack

- Frontend: Vue 3, TypeScript, Vite, Tailwind CSS.
- Backend: Spring Boot 3, Java 17.
- Database: H2 for local development, PostgreSQL through a Spring profile when available.
- Testing and CI: JUnit, Vitest, GitHub Actions.

## Local Development

Prerequisites:

- Java 17.
- Maven.
- Node.js and npm.

Run the API:

```powershell
cd backend
mvn spring-boot:run
```

Run the web app:

```powershell
cd frontend
npm install
npm run dev
```

The frontend runs on `http://localhost:5173` and proxies `/api` requests to `http://localhost:8080`.

PostgreSQL is not required for the current scaffold. When PostgreSQL is available, run the API with the `postgres` profile and set `DATABASE_URL`, `DATABASE_USERNAME`, and `DATABASE_PASSWORD`.

## MVP Scope

- Review marketing copy, product descriptions, customer support scripts, and internal policy drafts.
- Detect privacy, misleading disclosure, suitability, and auditability risks.
- Keep every AI finding explainable with source text, reason, severity, and suggested fix.
- Require a human reviewer before any final approval.

## Project Documents

- `PRD.md`: product requirements and MVP boundaries.
- `USER_STORIES.md`: user workflows.
- `ARCHITECTURE.md`: system design.
- `TASKS.md`: implementation backlog.
- `AGENTS.md`: Codex working rules for this project.
- `docs/AUTOMATION.md`: GitHub Actions, GitHub MCP, and agent collaboration workflow.
- `docs/DEVELOPMENT_TEAM.md`: active development team workflow.
- `docs/SECURITY.md`: MVP security notes and production blockers.
- `agents/product-domain/`: product-internal compliance agent prompts.
- `agents/dev-team/`: active development team agent instructions.
- `agents/dev-workflow/`: development workflow agent instructions for Codex-assisted work.
