# Assumptions and unresolved decisions

1. All MVP currency is INR. Gateway amounts are integer paise; application wallet amounts use `DECIMAL(19,2)`.
2. The wallet ledger is an internal restricted accounting record, not a claim that PrimePay is authorized to operate stored-value wallets. Obtain qualified India-specific legal/compliance advice before real funds are accepted.
3. No demo user, opening balance, provider response, fee, tax, commission rate, card limit or transaction fixture is seeded. An administrator is bootstrap-created only from environment values; use a unique local password.
4. Razorpay order capture requests automatic capture. Funds credit only after provider-authoritative `captured` state. Payment capture is not settlement.
5. On uncertain order creation, preserve the internal record and return a conflict on repeated idempotency; an operator must reconcile it. The scheduled job reconciles only orders with a stored provider order ID.
6. Refund reservation temporarily reduces wallet available balance. If the wallet lacks available funds, a refund cannot be initiated. The business must approve this policy and reserve/release treatment.
7. Commission rules can be created and activated by admins, but no commission calculation/credit policy is applied. Define eligible transaction types, hierarchy, rounding, reversals, effective dates and approvals first.
8. Payout/withdrawal, bank-beneficiary onboarding, BBPS and all 20 bill categories, QR, insurance/travel/rent/other provider products remain unavailable until separate provider contracts, credentials, operational controls and approvals exist. No bank details are collected.
9. API credentials are issued once and revocable, but cannot authenticate API calls until scopes, resource boundaries and integration requirements are approved.
10. Notifications are generated only by future product events; the UI has a real empty state. Support tickets are account-scoped and have no external ticketing integration.
11. Login/order/verification/refund abuse limits are in-memory and per process/IP. Production must replace them with a distributed rate limiter (e.g. Redis/API gateway) and tested proxy/IP trust rules.
12. Authentication uses stateless 10-minute HS256 access JWTs and a rotating 14-day HttpOnly SameSite=Strict cookie. Production cookie Secure, proxy trust, key rotation and session invalidation requirements must be reviewed.
13. The existing Eclipse `.metadata` workspace directory was left untouched. Source requirement documents remain outside this workspace; temporary inspection copies are removed before handoff.
