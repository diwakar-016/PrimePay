# API reference

All paths below are under `/api/v1`. Protected routes require `Authorization: Bearer <access-token>`, unless noted. Error responses are sanitized and include status, message, path and correlation ID.

| Method | Path | Purpose / access |
|---|---|---|
| POST | `/auth/login` | Email/password authentication; sets HttpOnly rotating refresh cookie. Rate-limited. |
| POST | `/auth/refresh` | Rotate refresh cookie; returns short-lived access token. |
| POST | `/auth/logout` | Revoke refresh token and clear cookie. |
| GET | `/users/me` | Current identity/profile. |
| GET | `/dashboard/summary` | Real role-local wallet balances and payment counts. |
| GET | `/dashboard/recent-transactions` | Current user's latest payment records. |
| POST | `/payments/orders` | Create Razorpay order; requires `Idempotency-Key` and amount. |
| POST | `/payments/verify` | Verify client callback signature and provider-side payment details. |
| GET | `/payments` | Current user's payment page. |
| GET | `/payments/{reference}` | Current user's payment status. |
| GET | `/payments/{reference}/receipt` | Receipt fields only after confirmed capture. |
| POST | `/payments/{reference}/refund` | Admin-initiated refund; `Idempotency-Key`, amount, reason. |
| POST | `/webhooks/razorpay` | Public; exact raw signature, event ID and encrypted inbox required. |
| GET | `/wallets/me` | Current user's main and commission balances. |
| GET | `/wallets/me/ledger?type=MAIN&page=0&size=25` | Current user's ledger entries. |
| GET | `/commissions/me` | Commission wallet balance. |
| GET | `/commissions/me/statement` | Commission ledger page. |
| GET/POST | `/admin/commission-rules` | Admin rule list/create; new rules are inactive. |
| PATCH | `/admin/commission-rules/{id}/active` | Admin activate/deactivate. |
| GET/POST | `/admin/users` | Admin account list/provisioning. |
| PATCH | `/admin/users/{id}/status` | Admin activate/suspend. |
| GET | `/distributors`, `/retailers` | Role-scoped directory lists. |
| GET | `/reports/transactions` | Current user's payment report page. |
| GET | `/reports/wallets?type=MAIN` | Wallet report and ledger rows. |
| GET | `/reports/wallets.csv?type=MAIN` | Current user's wallet CSV export. |
| GET | `/notifications` | Current user's notifications. |
| POST | `/notifications/{id}/read` | Mark own notification read. |
| GET/POST | `/support` | Current user's support tickets/create. |
| GET/POST | `/api-credentials` | List/issue own one-time API credential. API-key authentication is disabled. |
| DELETE | `/api-credentials/{id}` | Revoke own API credential. |
| GET | `/admin/audit` | Admin audit page. |
| GET | `/webhooks/admin/events` | Admin webhook status metadata; encrypted payload is not returned. |
| GET | `/public/capabilities` | Public provider availability and category status. |
| GET | `/actuator/health` | Liveness/readiness status. |

Swagger UI: `/swagger-ui/index.html`. This API does not expose a payout, bill-pay, QR, beneficiary-write, role-change, or external API-key authentication operation while those contracts are unconfigured.
