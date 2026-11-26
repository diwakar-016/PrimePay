# Provider integration boundaries

## Razorpay collection

Razorpay is the only provider integration enabled for wallet top-up by configuration. The backend creates orders, verifies Checkout HMAC values against the server-stored order ID, verifies provider payment state and only credits captured payments. The frontend never receives the key secret or webhook secret.

Required environment variables:

- `RAZORPAY_KEY_ID`
- `RAZORPAY_KEY_SECRET`
- `RAZORPAY_WEBHOOK_SECRET`

No real provider call is made in tests. Test Mode credentials and a reachable HTTPS webhook endpoint are required for manual acceptance.

## Payouts and beneficiaries

Payout, beneficiary validation and bank-account execution are intentionally disabled. Possession of Razorpay collection credentials does not imply payout access. Enablement requires an approved payout contract, merchant product approval, provider credentials, beneficiary verification policy, maker-checker rules, limits and a reversal policy.

## BBPS and billers

The 20 presentation categories are represented in the catalogue but are provider-unavailable until a contracted partner and credentials are configured. The code must not call a generic BBPS endpoint or imply a provider success without an adapter implementation and operational approval.

## Recharge, insurance, travel, rent, fees and other categories

Each service family requires a separate provider contract and capability adapter. Unapproved pricing, limits and fee schedules must not be seeded or displayed as policy.

## Reconciliation and operations

Every provider domain must record provider references, internal references, idempotency keys, provider status, reconciliation runs and compensating entries. Payout/bill/settlement outcomes must be reconciled independently from gateway capture and wallet posting.
