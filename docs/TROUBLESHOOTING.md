# Troubleshooting

| Symptom | Likely cause | Resolution |
|---|---|---|
| API exits because `JWT_SECRET` is short/missing | Signing key configuration is empty or shorter than 32 bytes | Supply a generated random key of at least 32 bytes; never commit it. |
| Flyway cannot connect | Wrong URL, database/user/password, MySQL not ready, or account lacks schema privileges | Verify MySQL 8, create the database and least-privilege user, check `DB_URL`, and re-run API startup. |
| Hibernate schema validation fails | Existing schema was manually changed or an older migration is absent | Use a clean database for the first install; do not enable `ddl-auto=update`; review `flyway_schema_history`. |
| Login says invalid credentials | No bootstrap account was configured, account is suspended, or credentials are wrong | Set bootstrap email/password on first startup (minimum 14 chars) or have an existing admin provision the account. |
| `/payments/orders` returns 503 | Razorpay key ID/key secret are not configured | Set Razorpay TEST credentials on backend only. This does not enable payouts or BBPS. |
| Order returns uncertain/outcome 502 | Provider network outcome was unknown | Keep the same idempotency key and check the internal reference; do not blindly create a new order. Reconcile it with Razorpay before retrying. |
| Webhook returns 401 | Raw body signature does not match configured webhook secret | Check Razorpay webhook secret and reverse-proxy body handling. Do not reserialize JSON before verification. |
| Webhook returns 503 | Encryption key absent or not valid base64 for 32 bytes | Set `WEBHOOK_PAYLOAD_ENCRYPTION_KEY`; the event is not acknowledged without durable encrypted storage. |
| Refund status is `RECONCILIATION_REQUIRED` | Refund API response/network outcome was uncertain | Check Razorpay refund state and reconcile the existing refund record before submitting another request. |
| `npm run build` cannot resolve packages | Dependencies were not installed or lockfile is stale | Run `npm ci` in `frontend/`; do not commit `node_modules`. |
| Browser is redirected to login repeatedly | Refresh cookie unavailable, expired, wrong path/domain/same-site, or proxy scheme issue | Inspect cookie attributes; use HTTPS in deployment and an allowlisted frontend origin. |
| Docker command not found | Docker Desktop is not installed/running | Install/start Docker Desktop or use a separately managed MySQL 8 instance. |

Never paste tokens, secrets, payment authentication data or raw provider payloads into support tickets or logs.
