# Deployment and operations

## Docker Compose

Docker Desktop is required. Copy `.env.example` to `.env`, replace all local placeholder values, and set a unique `DB_PASSWORD`, `MYSQL_ROOT_PASSWORD` and `JWT_SECRET`. Do not commit `.env`.

```powershell
Copy-Item .env.example .env
# Edit .env using a local secret generator/editor.
docker compose up --build
```

Compose starts MySQL 8.4 with a health check, the Spring API (port 8080), and Nginx frontend (port 5173). Flyway migrates the MySQL schema during API startup. Set bootstrap administrator credentials only for first provisioning. Set `COOKIE_SECURE=true` when TLS is correctly terminated at a trusted proxy. Keep Razorpay and webhook values out of the frontend environment.

## Railway staging deployment

The private frontend Docker image supports Railway's assigned `PORT` and can proxy API requests to a backend over Railway private networking. Keep the backend and database private; expose only the frontend service.

1. Connect the private GitHub repository to Railway and create a project/environment. Create a persistent MySQL service named `MySQL` so the variable references below resolve.
2. Add a backend service from the repository with root directory `backend` and its Dockerfile. Keep it private and listen on port `8080`.
3. Configure the backend's database variables using Railway's MySQL service references:
   - `DB_URL`: `jdbc:mysql://${{MySQL.MYSQLHOST}}:${{MySQL.MYSQLPORT}}/${{MySQL.MYSQLDATABASE}}?serverTimezone=UTC`
   - `DB_USERNAME`: `${{MySQL.MYSQLUSER}}`
   - `DB_PASSWORD`: `${{MySQL.MYSQLPASSWORD}}`
   - Set unique `JWT_SECRET`, `WEBHOOK_PAYLOAD_ENCRYPTION_KEY`, and bootstrap administrator credentials as Railway secrets. Set `COOKIE_SECURE=true`. Keep Razorpay values empty for a demo; use test credentials only for an explicitly approved test environment.
4. Add a frontend service from the same repository with root directory `frontend`. Set `API_UPSTREAM` to `http://<backend-private-hostname>:8080`, using the backend's actual private-network hostname shown in Railway (do not assume it matches the service display name). Railway's generated `PORT` is used by Nginx. Generate a public domain for the frontend only.
5. Set backend `CORS_ORIGINS` to the frontend's HTTPS origin. Confirm cookies use HTTPS and that the backend and MySQL have no public domains.

The frontend proxy exposes only health/readiness endpoints, not actuator metrics. Do not treat this staging setup as production-ready. Follow the go-live checklist below before using real payments or customer data.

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
