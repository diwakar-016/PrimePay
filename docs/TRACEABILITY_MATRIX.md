# PrimePay source traceability matrix

This file is the consolidated source-to-implementation record. Detailed implementation mapping is maintained in [TRACEABILITY.md](TRACEABILITY.md).

## Source documents

- `PrimePay_Complete_Application_Prompt.docx` — original technical scope and Razorpay requirements.
- `PrimePay_Presentation.pdf` — product capabilities and visual/reference screens.
- `PrimePay_Validated_Master_Generation_and_Testing_Prompt.docx` — consolidated master validation specification.

## Required delivery areas

| Area | Source | Implementation/evidence | Status |
|---|---|---|---|
| Auth/RBAC/hierarchy | Master + technical prompt | Backend security and user modules | Implemented MVP; broader integration tests remain |
| Dashboard | PDF p.3 | Dashboard API and React route | Implemented with API-backed values |
| Bill catalogue | PDF p.4 | Capabilities and category UI | 20 categories represented; provider disabled |
| Transactions | PDF p.5 | Payments/wallet/transaction routes | Implemented MVP; unified payout/bill table remains partial |
| Add funds | PDF p.6 | Payment order/Checkout/refund boundaries | Implemented; Test credentials required |
| Withdrawals/beneficiaries | PDF p.7 | Payout state and disabled UI | Safely disabled; provider contract required |
| Reports | PDF p.8 | Report API and React route | Implemented for wallet-ledger scope |
| Distributors | PDF p.9 | Scoped directory and provisioning | Implemented MVP |
| Retailers | PDF p.10 | Scoped directory and provisioning | Implemented MVP |
| Wallet/ledger/Razorpay | Original technical prompt | Backend payment, wallet and webhook modules | Implemented and unit-tested; external acceptance blocked |
| Security/ops/docs | Consolidated master prompt | Security headers, audit, Docker and docs | Implemented partial; production gates documented |

The source documents have been retained outside the repository and should be copied into a controlled source-document archive when this application is delivered to a release repository.
