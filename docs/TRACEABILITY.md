# Requirement traceability matrix

Source: `PrimePay_Complete_Application_Prompt.docx`, the supplied PrimePay product presentation, and the consolidated master prompt. Source documents remain outside this workspace. Test names refer to executable tests in `backend/src/test/java/com/primepay`.

| Requirement / screen | Implementation surface | API / schema | Automated evidence | Coverage status |
|---|---|---|---|---|
| Java 21 / Spring Boot 3 / Maven | `backend/pom.xml`, application config | MySQL / Flyway | Maven clean test | Implemented |
| React / Vite / TypeScript / MUI / responsive navigation | `frontend/src/App.tsx`, `main.tsx`, `styles.css` | `/api/v1` client | Vite TypeScript production build | Implemented |
| MySQL 8, Flyway, Docker Compose | `backend/src/main/resources/db/migration`, root compose, Dockerfiles | V1 core, V2 API keys | Isolated clean-MySQL run pending final verification | Compose authored; Docker unavailable in environment |
| Login, logout, refresh rotation, revocation, BCrypt, role enforcement | `auth/`, `security/`, `UserAccount` | `users`, `refresh_tokens` | Signature tests cover HMAC, not end-to-end auth DB flow | Implemented; integration coverage gap documented |
| User hierarchy / distributor-scoped retailers | `UserAdminController` | `users.parent_id`, role/status | No MySQL-backed boundary test yet | MVP list/provision/status routes; automated integration gap |
| Main and commission wallets | `wallet/`, `CommissionController` | `wallets` | `WalletInvariantTest` | Implemented |
| Immutable ledger, row lock, idempotency, exact INR | `WalletService`, `LedgerEntry`, `Money` | `wallet_ledger` unique ref / check | `WalletInvariantTest`, `MoneyTest` | Implemented; MySQL concurrency test outstanding |
| Razorpay order / exact paise / callback / authoritative capture | `PaymentService`, `RazorpayClient`, `PaymentController`, `AddMoney` | `payments` | `MoneyTest`, `ProviderSignatureTest` | Provider client implemented; live Test Mode unverified without credentials |
| Signed webhook, encrypted raw inbox, unique event, retries | `WebhookService`, `WebhookController`, operations page | `webhook_inbox` | `ProviderSignatureTest` validates exact raw bytes | Implemented; webhook DB/retry integration test outstanding |
| Payment reconciliation | `PaymentReconciliationJob` | pending payments | No scheduler/provider mock integration test | Implemented with bounded job; no provider credentials in this environment |
| Refund and wallet reversal/reservation | `PaymentService`, `Refund`, webhook processing | `refunds`, `wallet_ledger` | No provider refund integration test | Admin API implemented; Test Mode required |
| Dashboard | `Dashboard` component | `/dashboard/summary`, `/dashboard/recent-transactions` | Frontend build | Real backend data and empty states; trend derived from recent ledger page |
| Add Funds / wallet top-up | `AddMoney` component | `/payments/orders`, `/payments/verify` | Frontend build + money/signature unit tests | Razorpay Checkout wired; test credentials needed for end-to-end |
| Other product funding/category or card-limit model | Add Money screen | No approved commercial rule schema | None | Explicitly inactive/not offered; no rates or limits fabricated |
| Main wallet / commission wallet | `WalletPage`, commission balance/statement | `/wallets/me`, `/commissions/me`, ledger | Wallet invariant tests | Implemented |
| Transactions / detail / receipt / filters | `Transactions`, `TransactionDetail` | `/payments`, `/payments/{ref}`, receipt | Frontend build | Pay-ins supported; filters are client-side; unified payout/bill/refund table not implemented |
| Reports / exports | `Reports` | `/reports/wallets`, CSV | Frontend build | Wallet/commission ledger exports; date/search filters and transaction CSV are not implemented |
| Distributors | `Directory`, `UserAdminController` | `/distributors`, `users` | Frontend build | Role-scoped list and admin provisioning; balance/last-transaction aggregates absent |
| Retailers | `Directory`, `UserAdminController` | `/retailers`, `users.parent_id` | Frontend build | Distributor-scoped list and admin provisioning; balance/last-transaction aggregates absent |
| Commission rules/history | `CommissionController`, provider settings | `commission_rules`, `commission_entries` | Frontend build | Admin rule create/activate/deactivate; no automatic calculation or entries until policy approval |
| Withdraw funds | Disabled screen, `PayoutProvider`, `PayoutStateMachine` | No payout execution API | `PayoutStateMachineTest` | Explicitly disabled; transition model present; no false success |
| Beneficiaries / bank accounts | Disabled screen | No account data collected | N/A | Explicitly disabled pending provider, verification and encrypted workflow |
| Bill payment service categories | `BillPayments`, capabilities, `BillPaymentProvider` | Public capabilities route | Frontend build | All 20 source categories shown unavailable; provider contract present; no configured bill lifecycle or transactions |
| QR payments | No route by design | `qrPayments.available=false` | N/A | Disabled; no decorative/false QR flow |
| Notifications | `Notifications` | `notifications` | Frontend build | Current-user read/list; real empty state; no event producers yet |
| Support | `Support` | `support_tickets` | Frontend build | Account-scoped create/list |
| API credentials | `ApiKeys`, API credential controller | `api_credentials` | Frontend build | Issue once/hash/revoke; key authentication/scopes disabled |
| Profile & settings | `Profile` | `/users/me` | Frontend build | Read-only account profile; password/MFA workflows not implemented |
| Admin user/role management | `Users` | `/admin/users`, status route | Frontend build | Provision, activate/suspend; no full role update/self-service invitation |
| Provider settings | `Providers` | capabilities, commission rules | Frontend build | Server-readiness + commission admin; credentials use environment only |
| Audit & operations/webhooks | `Operations` | `/admin/audit`, `/webhooks/admin/events` | Frontend build | Safe metadata/status only; encrypted raw payload hidden |
| Observability/health/correlation | filters, API handler, Actuator | health/metrics | Backend compile/test | Health and correlation present; external metrics registry/alerts not configured |
| Security threat model / setup / deployment docs | `docs/` | N/A | Documentation review | Included; see production blockers |

This matrix records limitations instead of implying unsupported categories, screens, tests or provider outcomes are live.
