# Architecture

## Components

- `backend/`: Java 21, Spring Boot 3.5, Spring MVC, Spring Security, JPA, Flyway, Actuator, springdoc OpenAPI, MySQL Connector/J.
- `frontend/`: React 19, Vite, TypeScript, Material UI, React Router and Recharts.
- `database/`: companion migration inventory; canonical executable SQL lives in `backend/src/main/resources/db/migration` and runs through Flyway.
- `docker-compose.yml`: MySQL 8.4, API and Nginx-served SPA.

All REST endpoints use `/api/v1`. DTOs are used for account, wallet ledger, notification, support, webhook operations and payment boundaries. Hibernate schema mode is `validate`; Flyway owns DDL.

## Financial data model

`users` has one role and optional distributor parent. New eligible accounts receive unique `MAIN` and `COMMISSION` wallets. `wallets.available_balance` is guarded by a pessimistic row lock and Hibernate version. `wallet_ledger` records direction, amount, opening/closing balances and a unique wallet/reference pair; application code exposes no update/delete operation. Main and commission balances are separate.

Payments are internal PrimePay records with a unique reference, owner, wallet, request idempotency key, exact `DECIMAL(19,2)` INR amount, Razorpay order/payment IDs and a constrained state flow. Refresh tokens are stored only as SHA-256 digests. API credential secrets are returned once and stored as SHA-256 digests. Valid Razorpay webhook bytes are AES-GCM encrypted in `webhook_inbox` after exact-byte signature verification.

## Payment concurrency and state

1. A unique `(user_id, idempotency_key)` row is committed before the outbound order request.
2. The gateway order ID is saved only from a server-to-server Razorpay response. Unknown outcomes remain internal `CREATING` and are not blindly retried.
3. Checkout verification loads the user-owned payment, checks HMAC over the stored order ID and payment ID, fetches the provider payment, and matches order, amount in paise and currency.
4. Capture processing locks the payment then the user's main wallet. The payment state, unique ledger reference and balance mutation commit within one transaction. Duplicate capture is idempotent.
5. The public webhook verifies the signature over raw bytes, persists the encrypted event before acknowledgement, then processes it. Failed inbox records retry up to eight times. A scheduled Razorpay order-payments reconciliation checks pending/authorized orders.
6. Refund requests reserve wallet funds in a compensating ledger entry; processed/failed provider events settle or release that reservation.

## Authorization and operations

The API uses stateless HMAC JWT access tokens (10 minutes by default) and rotating 14-day refresh tokens in HttpOnly/SameSite cookies. Method-level role checks protect admin actions. User identity comes only from the verified access token. CORS is allowlisted from `CORS_ORIGINS`; request IDs are returned in `X-Correlation-ID`. Actuator exposes health, metrics and info; Swagger is available for API discovery.

The rate limiter is process-local and intended as a development/MVP abuse control, not a distributed production limiter. See the go-live gates in [SECURITY.md](SECURITY.md).
