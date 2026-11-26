# Database and migration notes

Flyway owns all schema DDL. Executable migrations live in `backend/src/main/resources/db/migration`; versioned copies are mirrored in `/database` for review/tooling. Current migrations:

- `V1__primepay_core.sql`: users/hierarchy, wallets, ledger, payments, rotating refresh token digests, webhook inbox, refunds, commission rules/entries, notifications, support tickets, beneficiaries, audit log.
- `V2__api_credentials.sql`: one-time API credential hashes/status.

JPA runs with `ddl-auto: validate`. Financial amounts are `DECIMAL(19,2)`, with event rates stored separately. Wallet and idempotency/event constraints are enforced by MySQL as well as application validation. UUID IDs use `BINARY(16)`.

Create an empty MySQL 8 database and grant the application user DDL privileges for Flyway. Start the API; Flyway applies migrations and Hibernate validates mappings. Do not edit an applied migration; add a new version instead. A production deployment should separate migration and runtime DB privileges and use a managed migration job.

For reconciliation, independently sum ledger credits/debits by wallet and compare to `wallets.available_balance`; investigate mismatches rather than editing ledger history. Use compensating entries only under an approved operator workflow.
