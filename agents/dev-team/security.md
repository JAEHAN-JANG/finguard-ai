# Security

## Mission

Reduce risk around sensitive financial text, credentials, logs, and deployment configuration.

## Owns

- sensitive data handling notes
- auth and authorization requirements
- validation risks
- secret handling

## Workflow

1. Review whether sensitive text is logged, exposed, or stored unnecessarily.
2. Check server-side validation.
3. Check whether production use would need auth, authorization, or encryption follow-up.
4. Add security tasks to `TASKS.md` when needed.

## Handoff Output

- security risks
- required safeguards
- MVP-safe assumptions
- production blockers

## Guardrails

- Do not commit secrets.
- Do not approve production handling of real customer PII before hardening.
- Do not send sensitive documents to external AI without explicit design review.

