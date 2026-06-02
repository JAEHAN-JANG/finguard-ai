# Development Team Workflow

FinGuard AI development uses a small agent team. Each role owns a narrow part of the work, but no role can approve regulatory compliance or replace a human reviewer.

## Team Roles

- Planner: selects the next small task and updates `TASKS.md`.
- Architect: confirms API and data model boundaries.
- Frontend: builds Vue reviewer workflows.
- Backend: builds Spring API behavior and auditability.
- QA: verifies behavior and blocked checks.
- Security: checks sensitive data handling and production blockers.
- DevOps: manages GitHub Actions, GitHub MCP handoff, and deployment setup.
- Release: prepares PR, merge, and release readiness notes.

## Operating Loop

1. Planner picks one task.
2. Architect defines the contract.
3. Backend and Frontend implement the slice.
4. QA verifies it.
5. Security reviews risk if sensitive text, auth, AI, or deployment is touched.
6. DevOps checks CI/CD and GitHub readiness.
7. Release prepares PR notes and merge readiness.

## GitHub Flow

- Work should happen on branches named `feature/<short-task>`, `fix/<short-task>`, or `chore/<short-task>`.
- Every PR should use `.github/pull_request_template.md`.
- Every task issue should use `.github/ISSUE_TEMPLATE/agent-task.yml`.
- Auto-merge may be enabled only after required CI checks pass and branch protection is configured.
- Add the `auto-merge` label only to non-draft PRs that may squash-merge after required checks pass.
- Main branch merges should be performed through PRs, not direct pushes, once the GitHub repository exists.

## Current Limitation

This workspace is not currently a Git repository and has no GitHub remote. GitHub MCP actions that need `owner/repo`, branch refs, PRs, or merge operations are blocked until the repository is initialized and pushed.
