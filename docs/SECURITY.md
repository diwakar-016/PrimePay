# Security model and go-live checklist

## Assets and trust boundaries

Assets include account credentials, access/refresh tokens, Razorpay secrets, provider payment state, wallet balances/ledger, beneficiary data (not collected in this MVP), webhook payloads, and support/audit records. Trust boundaries are the browser/API, API/MySQL, API/Razorpay, public webhook ingress and operator/admin actions.

## Controls implemented

- BCrypt password hashes (cost 12), account status checks, generic login errors and in-memory login throttling.
- 10-minute signed JWT access tokens; refresh tokens are random, stored only by SHA-256 digest, rotated on refresh and revoked at logout. Refresh secrets use HttpOnly/SameSite=Strict cookies. Do not store access tokens in persistent browser storage.
- Stateless Spring Security, method-level role checks, authenticated user IDs from verified JWT, ownership filters on payments/ledger/support/notifications/API credentials, and distributor-parent scoping on retailer lists.
- Bean validation on account, amount, refund, support and commission-rule inputs; parameterized JPA; DTO output instead of serializing sensitive persistence entities.
- Fixed HTTPS Razorpay API origin, bounded connection/read timeouts, server-only Basic auth credentials, constant-time HMAC checks, and exact raw webhook bytes for signature validation.
- Valid raw webhook bodies are encrypted with AES-256-GCM and a separately configured 32-byte `WEBHOOK_PAYLOAD_ENCRYPTION_KEY`; only non-payload metadata is exposed to operations screens. Unique event IDs, bounded processing attempts and safe error labels prevent duplicate credits.
- Row locks, database unique constraints, non-negative balance checks, immutable ledger API, compensating refund postings and transaction-scoped balance changes.
- CORS allowlist, CSP/frame protections, request correlation IDs, generic server errors, no credential logging, and limited in-memory request rate controls for login/order/verify/refund.
- API credential secrets are generated from secure random bytes, returned only at creation and SHA-256 hashed in storage; API-key authentication is intentionally disabled.

## Threat notes

| Threat | MVP mitigation | Remaining work |
|---|---|---|
| Credential theft/brute force | BCrypt, rate limits, short access JWT, refresh rotation | MFA, breached-password controls, distributed limiter, session/device management |
| IDOR / role escalation | JWT owner identity, method authorization, DTOs, parent checks | Expand integration tests for every role/scope and review admin maker-checker |
| Replay/duplicate payment | Unique idempotency and references; payment/wallet locks; webhook event uniqueness | Production load/concurrency tests on MySQL and queue-backed inbox worker |
| Forged callback/webhook | HMAC constant-time verification, authoritative payment fetch, exact raw bytes | HTTPS ingress, secret rotation, signature-negative integration tests against deployed reverse proxy |
| SSRF/provider compromise | Fixed Razorpay host, server-side secret, timeouts | Egress firewall, secret manager, rotation/runbooks, provider anomaly alerting |
| SQL injection/XSS | Spring Data parameters; React escaped rendering | Content security policy tuning and dependency scanning |
| Webhook PII disclosure | AES-GCM payload encryption, admin metadata DTO | Retention schedule, KMS-managed encryption key and encryption-key rotation/versioning |
| Wallet race/negative balance | Pessimistic row lock, optimistic version, unique ledger reference, DB check | MySQL concurrency and failover tests; accounting reconciliation under production load |
| Admin misuse | Audit log, backend role checks | Maker-checker, MFA, approval policy, immutable remote audit sink |

## Production release blockers

- No regulatory/legal assertion is made. Obtain qualified India-specific legal/compliance advice for the wallet business model and funds custody.
- Razorpay merchant onboarding, live keys, approved webhook URL/secrets, settlement reconciliation and formal refund operations are owner supplied.
- BBPS and payout providers require separate approved contracts, credentials, operational risk controls, beneficiary handling and reconciliation. Their UI remains disabled.
- Replace process-local rate limiting; configure TLS termination, trusted proxy boundaries, secure cookie flags, CORS origins, CSP, secret manager/KMS, database least privilege, backups, restore drills, monitoring and incident response.
- Review and test retention/deletion for encrypted webhook PII, support data and audit events. Rotate JWT, Razorpay, webhook and webhook-encryption secrets with planned key-version procedures.
- Add high-coverage MySQL integration, property/concurrency, penetration and dependency/SAST scans before handling real funds.
