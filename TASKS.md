# Tasks

## Phase 0 - Project Definition

- [x] Create initial project docs.
- [x] Define MVP scope.
- [x] Define initial product-domain agent roles.
- [x] Reorganize agent docs into product-domain and dev-workflow groups.
- [x] Add GitHub agent-task and pull request collaboration templates.
- [x] Add Codex daily workflow automation.
- [x] Create active development team agents.
- [x] Confirm exact technical stack: Vue 3 frontend, Spring Framework backend, H2 local DB, PostgreSQL production DB.
- [x] Scaffold or verify the web app baseline.

## Phase 1 - App Foundation

- [x] Create Vue 3 TypeScript app.
- [x] Create Spring Boot API app.
- [x] Add Tailwind CSS.
- [x] Add typecheck and test scripts.
- [x] Add base layout and review workspace.
- [x] Add GitHub Actions CI.
- [x] Add GitHub Actions CD artifact workflow.
- [x] Add PR governance and auto-merge workflow rules.
- [x] Add Dependabot and CodeQL security automation.
- [x] Add backend controlled API error responses.
- [x] Add report export sensitive-content warning.
- [ ] Add formatting and lint configuration.
- [ ] Install or expose Maven on PATH for backend verification.
- [ ] Install or expose npm on PATH for frontend verification.
- [ ] Initialize Git repository and connect GitHub remote.
- [ ] Use GitHub MCP to inspect the first CI run after pushing to GitHub.
- [ ] Configure GitHub branch protection and required checks.
- [ ] Enable repository auto-merge after branch protection is configured.

## Phase 2 - Review Workflow

- [x] Add document input screen.
- [x] Add review run creation.
- [x] Add mock agent findings.
- [x] Add findings dashboard.
- [x] Add finding status updates.

## Phase 3 - Persistence

- [ ] Add PostgreSQL schema.
- [ ] Add document, review run, finding, and audit event tables.
- [ ] Persist review results.
- [ ] Add audit event writes for key actions.
- [ ] Define retention and deletion policy for sensitive review documents.

## Phase 4 - AI Agents

- [ ] Implement Privacy Agent.
- [ ] Implement Policy Agent.
- [ ] Implement Risk Agent.
- [ ] Implement Reviewer Agent.
- [ ] Add structured output validation.
- [ ] Define external AI data handling policy before sending sensitive documents.

## Phase 5 - Reports and Deployment

- [x] Add advisory report export with report-generation audit event.
- [ ] Add Playwright E2E tests.
- [ ] Select production hosting target for Vue frontend, Spring API, and PostgreSQL.
- [ ] Configure deployment secrets.
- [ ] Replace artifact-only CD with target-specific deployment.
- [ ] Document environment variables.
- [ ] Add authentication and authorization before production document review.
