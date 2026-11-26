# Threat model

## Protected assets

- User credentials and refresh sessions
- Wallet balances and immutable ledger records
- Razorpay credentials, webhook secrets and provider payloads
- Beneficiary and bank information
- Distributor/retailer hierarchy and transaction privacy
- API credentials and administrative audit trails

## Identity and trust boundaries

Browsers are untrusted. Backend identity comes from the authenticated security context; wallet ownership and hierarchy scope must not be derived from browser-supplied user IDs. Provider callbacks and Razorpay Checkout browser results are untrusted. Server-to-server provider state and signed raw webhooks are authoritative only after validation.

## Threat scenarios and controls

- Credential stuffing: BCrypt passwords, login throttling, short-lived access tokens and refresh rotation/revocation.
- Replay/double-credit: idempotency keys, gateway-order uniqueness, webhook event uniqueness, stored payment state and wallet/ledger transaction locks.
- XSS/token theft: memory-held access token, refresh token cookie with SameSite controls, CSP/security headers and output escaping.
- CSRF: HttpOnly refresh cookie, SameSite=Strict and bearer access-token API usage.
- SQL injection: JPA parameterization and Bean Validation; no dynamic SQL from user input.
- IDOR/mass assignment: server-derived identity, role checks, hierarchy scoping and DTO boundaries.
- SSRF: provider endpoints must be allowlisted/configuration-validated; no arbitrary URL fetching from user input.
- Secret disclosure: environment/secret manager only, redacted logs, secret-only-once API credentials and no provider secret in frontend bundles.
- Duplicate/out-of-order webhooks: exact raw-body signature verification, unique event ID, durable inbox and bounded retry/dead-letter workflow.
- Ledger corruption: database constraints, row locks, immutable ledger service rules and compensation instead of mutation/deletion.

## Residual risks / owner actions

Install a distributed rate limiter, secrets manager/KMS integration, MFA, DLP/export controls, WAF, SIEM alerting, fraud monitoring, external pen test and periodic key rotation before real-money launch.
