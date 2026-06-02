# AGENTS.md

## Project Mission

Build FinGuard AI as a production-shaped MVP for financial compliance review. The app should demonstrate secure, explainable, human-reviewed AI agent workflows.

## Agent Document Structure

- `agents/product-domain/`: Product-internal compliance agents that will eventually run inside FinGuard AI.
- `agents/dev-team/`: Active development team roles for Planner, Architect, Frontend, Backend, QA, Security, DevOps, and Release.
- `agents/dev-workflow/`: Development workflow agents that guide planning, architecture, frontend, backend, QA, security, DevOps, and release work.

## Required Work Sequence

1. Read `AGENTS.md`, `PRD.md`, `USER_STORIES.md`, `ARCHITECTURE.md`, and `TASKS.md`.
2. Identify which development workflow agent role is most relevant:
   - Active team runbook: `docs/DEVELOPMENT_TEAM.md`.
   - Active team agents: `agents/dev-team/`.
   - Planning and backlog: `agents/dev-workflow/planner.md`.
   - System design and data models: `agents/dev-workflow/architect.md`.
   - Vue UI work: `agents/dev-workflow/frontend.md`.
   - Spring API and domain logic: `agents/dev-workflow/backend.md`.
   - Tests and verification: `agents/dev-workflow/qa.md`.
   - Sensitive data and access control: `agents/dev-workflow/security.md`.
   - CI/CD and deployment: `agents/dev-workflow/devops.md`.
   - Release readiness: `agents/dev-workflow/release-manager.md`.
3. Check the relevant agent document before implementing.
4. Keep each change small, testable, and reviewable.
5. Update `TASKS.md` when work is completed, added, split, or deferred.
6. Run available checks before finalizing implementation work, and report any blocked checks.

## GitHub and Automation Workflow

- Use GitHub Actions as the default CI/CD path.
- Use GitHub MCP tools to inspect workflow runs, jobs, logs, artifacts, and rerun failed jobs when a GitHub repository remote is available.
- Use `.github/pull_request_template.md` to record how Planner, Architect, Frontend, Backend, QA, Security, DevOps, and Release Manager contributed to a change.
- Use `.github/ISSUE_TEMPLATE/agent-task.yml` to track small role-led development tasks.
- Keep CI/CD changes in small increments and document deployment secrets only by name, never by value.
- CD must not imply production compliance approval; it only packages or deploys software.

## Working Rules

- Read `PRD.md`, `ARCHITECTURE.md`, and `TASKS.md` before making significant changes.
- Keep changes small and reviewable.
- Update `TASKS.md` when completing or adding work.
- Prefer explicit data models and structured outputs over free-form strings.
- Treat uploaded documents as sensitive.
- Do not design the product as legal advice, investment advice, or automated regulatory approval.
- Human review must remain part of the workflow.
- Add tests when implementing behavior that can regress.
- Run available checks before finalizing implementation work.

## Product Guardrails

- Use advisory language.
- Preserve the source text for every finding.
- Include reasoning, category, severity, and suggested remediation for every finding.
- Keep an audit log for review creation, finding status changes, and report generation.
- Never claim regulatory compliance is guaranteed.

## Preferred Implementation Style

- Vue 3 and TypeScript for frontend app code.
- Spring Framework / Spring Boot for backend API code.
- Server-side validation for all structured AI outputs.
- Clear separation between UI, data access, and agent logic.
- Simple, practical UI over decorative complexity.

## Deployment Guardrails

- CI must run backend and frontend checks for pull requests.
- CD may build release artifacts before production hosting is finalized.
- Production deployment with real customer PII requires security hardening, authentication, authorization, and explicit review.
- A release is not complete until test results, known risks, and next steps are documented.

## Product-Domain Agent Output Contract

Every product-domain AI finding must be structured and traceable:

- `sourceText`
- `category`
- `severity`
- `reason`
- `suggestedFix`
- audit event linking the finding to review creation, status changes, and report generation.
