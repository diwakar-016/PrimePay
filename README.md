# PrimePay

PrimePay is a provider-safe fintech MVP with a Java 21 / Spring Boot 3 backend, React / TypeScript frontend, MySQL 8 schema migrations, JWT sessions, main and commission wallets, an immutable ledger, and a Razorpay collection adapter. No live provider credentials, rates, balances, or successful transactions are included.

## Prerequisites

- Java 21 and Maven 3.9+
- Node.js 20+ and npm
- MySQL 8.0+ (or Docker Desktop for the Compose setup)
- Razorpay TEST credentials only for manual checkout validation

Docker is not required for local development. The Compose file includes MySQL, API and web services.

## Local setup (PowerShell)

1. Create a MySQL database and a dedicated user with schema privileges. Do not use the MySQL root account in a deployed environment. For example, from a privileged MySQL session:

```sql
CREATE DATABASE primepay CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
CREATE USER 'primepay'@'localhost' IDENTIFIED BY 'replace-with-a-local-password';
GRANT ALL PRIVILEGES ON primepay.* TO 'primepay'@'localhost';
```

2. Configure environment variables in the terminal running the backend (values below are examples; generate unique local secrets):

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/primepay?serverTimezone=UTC'
$env:DB_USERNAME = 'primepay'
$env:DB_PASSWORD = '<generate-a-unique-local-db-password>'
$env:JWT_SECRET = '<at least 32 cryptographically random bytes>'
$env:CORS_ORIGINS = 'http://localhost:5173'
$env:PRIMEPAY_BOOTSTRAP_ADMIN_EMAIL = 'admin@example.com'
$env:PRIMEPAY_BOOTSTRAP_ADMIN_PASSWORD = '<generate-a-unique-strong-password>'
# Optional. Keep all Razorpay values server-side; never put key secrets in Vite variables.
$env:RAZORPAY_KEY_ID = ''
$env:RAZORPAY_KEY_SECRET = ''
$env:RAZORPAY_WEBHOOK_SECRET = ''
# Required to accept and durably retain encrypted raw webhook payloads (base64 for 32 random bytes).
$env:WEBHOOK_PAYLOAD_ENCRYPTION_KEY = '<base64-encoded 32-byte key>'
```

Use unique credentials for every environment. Do not commit `.env` files or reuse example credentials; rotate any credential that has been exposed.

3. Start the backend. Flyway creates the schema on startup; the bootstrap administrator is created only when both bootstrap variables are configured and the email does not exist.

```powershell
mvn -f .\backend\pom.xml spring-boot:run
```

4. In a second terminal, install and start the frontend:

```powershell
npm --prefix .\frontend ci
npm --prefix .\frontend run dev
```

Open <http://localhost:5173>. Swagger UI is at <http://localhost:8080/swagger-ui/index.html>; health is at <http://localhost:8080/actuator/health>.

The refresh token is an HttpOnly, SameSite=Strict cookie. The short-lived access token stays in frontend memory. Do not disable browser security controls.

## Verification commands

```powershell
mvn -f .\backend\pom.xml clean test
npm --prefix .\frontend run build
```

Run against a clean MySQL database to validate migrations and JPA schema validation. Live Razorpay calls are not part of automated tests. Docker Compose execution requires Docker Desktop and a local `.env` copied from `.env.example` with unique local database passwords.

## Financial/provider controls

- Top-up orders are created by the backend with integer paise amounts and an idempotency key.
- Client callbacks are untrusted; credit requires a valid Checkout HMAC and authoritative Razorpay payment state of `captured`, or a signed webhook / reconciliation result.
- Wallet postings use row locks, immutable ledger records, unique business references, and a transaction boundary.
- Refund requests reserve wallet funds while awaiting provider confirmation. A confirmed provider refund keeps the compensating debit; a failed provider refund releases the reservation.
- BBPS/bill payment, payouts, beneficiaries and QR flows are disabled. Razorpay collection credentials do not configure them.
- Commission rules are inactive when created; there are no seeded rates or automatic commission credits until commercial policy is approved.
- API secrets are shown once and stored as hashes. API-key authentication remains disabled pending scopes and an integration contract.

See [docs/ASSUMPTIONS.md](docs/ASSUMPTIONS.md), [docs/SECURITY.md](docs/SECURITY.md), [docs/PAYMENT_FLOW.md](docs/PAYMENT_FLOW.md), and [docs/BUILD_STATUS.md](docs/BUILD_STATUS.md) before deployment.
"# PrimePay" 
