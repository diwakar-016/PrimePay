# Deployment and operations

## Docker Compose

Docker Desktop is required. Copy `.env.example` to `.env`, replace all local placeholder values, and set a unique `DB_PASSWORD`, `MYSQL_ROOT_PASSWORD` and `JWT_SECRET`. Do not commit `.env`.

```powershell
Copy-Item .env.example .env
# Edit .env using a local secret generator/editor.
docker compose up --build
```

Compose starts MySQL 8.4 with a health check, the Spring API (port 8080), and Nginx frontend (port 5173). Flyway migrates the MySQL schema during API startup. Set bootstrap administrator credentials only for first provisioning. Set `COOKIE_SECURE=true` when TLS is correctly terminated at a trusted proxy. Keep Razorpay and webhook values out of the frontend environment.

## Non-container API/frontend

Use the steps in the top-level README, including a dedicated least-privilege MySQL account. Backend startup needs a 32-byte-minimum JWT secret. Signed Razorpay webhooks additionally require `WEBHOOK_PAYLOAD_ENCRYPTION_KEY`, a base64-encoded random 32-byte AES key; webhook ingress returns 503 when it is absent or invalid rather than acknowledging unpersisted events.

## Health, metrics, backups

- `/actuator/health` and `/actuator/health/readiness` are exposed for platform probes.
- Metrics endpoint `/actuator/metrics` is exposed only through the Actuator configuration; restrict it at the network layer. Do not expose metrics or Swagger publicly without policy.
- Back up MySQL using encrypted, access-controlled snapshots and a documented retention schedule. Example: `mysqldump --single-transaction --routines --triggers primepay > primepay.sql`; encrypt the backup before storage. Restore into an isolated database and verify Flyway history plus wallet/ledger reconciliation before promotion.
- The MVP does not add a metrics registry, alert routing, settlement reconciliation or external log sink. Add those before production.

## Go-live checklist

1. Confirm application, legal, compliance and provider approvals; choose wallet accounting and payout/refund policies.
2. Provision MySQL with least-privilege credentials, TLS, backups and tested restore; apply migrations to an empty staging DB.
3. Set unique managed secrets for JWT, database, Razorpay key/webhook and webhook AES key. Test rotation and recovery.
4. Restrict ingress/egress; configure trusted TLS proxy headers, secure cookies, allowlisted CORS, rate limiting, firewall and webhook signature routing.
5. Run clean builds/tests, MySQL migration/integration tests, security scans and Razorpay Test Mode checkout/webhook/refund/reconciliation walkthrough.
6. Configure Razorpay webhooks for supported events (`payment.captured`, `payment.failed`, `refund.processed`, `refund.failed`). Validate webhook encryption key and alerting before enabling top-up.
7. Complete controlled rollout with monitoring, reconciliation, incident and support runbooks. Never equate payment capture with settlement.
