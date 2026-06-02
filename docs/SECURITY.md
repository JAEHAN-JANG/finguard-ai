# Security Notes

FinGuard AI handles financial review text as sensitive content. The MVP is for development and demonstration until authentication, authorization, persistence hardening, and production deployment controls are completed.

## Current Safeguards

- API validation failures return controlled error messages instead of echoing request bodies.
- Unknown server failures return a generic API error response.
- Report generation writes a `REPORT_GENERATED` audit event.
- The report export UI warns that exported files may include sensitive source text.
- GitHub security automation includes Dependabot and CodeQL workflows.

## Production Blockers

- Add authentication and authorization before using real customer documents.
- Persist audit events in an immutable or append-only store.
- Define retention and deletion policies for documents, findings, and reports.
- Restrict CORS to approved production domains.
- Review external AI provider data handling before sending sensitive documents.
- Configure repository branch protection and required security checks.

## Secret Handling

- Do not commit secrets.
- Document secret names only.
- Store production values in GitHub Actions secrets or the deployment platform.

