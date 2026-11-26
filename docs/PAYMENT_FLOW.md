# Payment, ledger and refund flow

## Top-up

1. The authenticated browser submits an INR amount and `Idempotency-Key`. The owner is derived from JWT identity; the browser cannot select a wallet owner or trusted post-order amount.
2. Backend accepts INR 1.00?100,000.00 and at most two decimal places. `Money.toPaise` performs exact integer conversion.
3. A `CREATING` payment is saved with a unique user/idempotency constraint before calling the fixed Razorpay HTTPS API origin. The order uses automatic capture. A missing/uncertain provider result is not retried with a fresh order.
4. Checkout receives only public key ID, server-created order ID, paise amount, INR and internal reference. Closing Checkout does not mean payment success.
5. The backend checks HMAC-SHA256 (`stored_order_id|payment_id`) with the server key secret using constant-time byte comparison, fetches the payment, and verifies payment ID/order/amount/currency/status. `authorized` never credits.
6. A captured payment is locked and transitioned with one immutable main-wallet ledger credit and balance update. Unique references and row locks prevent concurrent duplicate credits.
7. Status refresh reads backend state. A scheduled job reconciles pending/authorized Razorpay orders. A valid signed webhook is persisted encrypted before 2xx acknowledgement, deduplicated by provider/event ID and retryable.

## Refunds

Only an admin can request a refund for a captured payment. The request is idempotent, limits total pending/processed refunds to the captured amount, and writes a wallet reservation debit before contacting Razorpay. A timeout/malformed provider result remains `RECONCILIATION_REQUIRED`; it is not shown as success. `refund.processed` preserves the debit as the compensating ledger entry; `refund.failed` releases the reserved amount with a new credit. The original top-up ledger credit is never edited/deleted.

## Test and live modes

Automated tests use local HMAC fixtures and mocks; they do not call Razorpay. Manual Test Mode validation requires owner-supplied test key ID/key secret, webhook secret and an HTTPS webhook endpoint configured in Razorpay. Live operation remains blocked pending merchant onboarding, approved business/legal model, live keys, production secret management, network controls, operational reconciliation and compliance review. Capture is not merchant settlement.

Webhook retention must be reviewed: the exact signed payload is stored as AES-GCM ciphertext under a separately supplied 32-byte encryption key. Restrict database access and define an approved retention/deletion policy before live launch.
