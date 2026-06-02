# Automation

## GitHub MCP Usage

Codex should use the GitHub MCP tools when a GitHub repository is connected and a repository full name is available.

Current MCP-supported operations in this environment are focused on GitHub Actions:

- Fetch workflow runs for a commit.
- Fetch jobs and steps for a workflow run.
- Fetch job logs.
- Fetch workflow artifacts.
- Re-run failed jobs or specific jobs.

Before using GitHub MCP, confirm the repository is initialized and has a remote such as `owner/finguard-ai`.

## Agent Collaboration Workflow

Development should move through these workflow agents:

1. Planner: choose the next small task and update `TASKS.md`.
2. Architect: confirm module boundaries, data models, and API contracts.
3. Frontend and Backend: implement the smallest useful UI/API slice.
4. QA: add or run focused tests and document blocked checks.
5. Security: check sensitive text handling, validation, and access-control implications.
6. DevOps: keep CI/CD, local setup, and environment documentation working.
7. Release Manager: summarize readiness, risks, and next release step.

This is a collaboration protocol for Codex-driven development. The product-domain agents in `agents/product-domain/` remain application behavior references, not autonomous deployment approvers.

## GitHub Actions

- `CI`: runs on pushes and pull requests to `main`, plus manual dispatch.
- `CD`: builds deployable backend and frontend artifacts on version tags or manual dispatch.
- `PR Governance`: checks branch naming and required PR template sections.
- `Auto Merge`: enables squash auto-merge for non-draft PRs labeled `auto-merge` when repository settings and required checks allow it.
- `CodeQL`: scans Java and TypeScript code for security issues.
- `Dependabot`: opens dependency update PRs for Maven, npm, and GitHub Actions.

The current CD workflow intentionally produces artifacts instead of deploying to a live target because the production hosting target and secrets are not confirmed yet.

## Codex App Automation

- `finguard-ai-daily-agent-workflow`: active weekday automation that reads the project docs, selects the next small task, applies feasible changes, updates `TASKS.md`, runs available checks, and reports blockers and the next step.

This automation should remain bounded by `AGENTS.md` and the workflow-agent guardrails. It should not deploy to production, handle real customer PII, or claim compliance approval without explicit human review.

## Repository Setup Checklist

- Initialize Git if needed.
- Push to GitHub and connect the remote.
- Enable GitHub Actions.
- Configure branch protection for `main` with required `CI` and `PR Governance` checks.
- Add `CodeQL` to required checks before production use.
- Enable repository auto-merge if the team wants `auto-merge` labeled PRs to merge after checks pass.
- Keep `finguard-ai-daily-agent-workflow` active if daily Codex-driven progress is desired.
- Add deployment secrets after a hosting target is selected.
- Use the pull request template to record workflow-agent collaboration and compliance guardrails.
- Use the Agent Task issue template for small implementation tasks.
