# Test results

Recorded 24 November 2026.

## Automated backend

Command: `mvn -B -f D:\PrimePay\backend\pom.xml clean test`

Result: PASS — exit 0; 13 tests, 0 failures, 0 errors, 0 skipped.

Executed suites cover money precision, provider signatures, payment service behavior, payout state transitions, wallet invariants and authentication service behavior. Comprehensive Spring MVC, Testcontainers MySQL concurrency and all provider-adapter integration cases remain owner-priority follow-up work.

## Frontend

Command: `npm --prefix D:\PrimePay\frontend test`

Result: PASS — exit 0; 1 test file passed, 1 test passed.

Command: `npm --prefix D:\PrimePay\frontend run build`

Result: PASS — exit 0; TypeScript and Vite production build completed. 1342 modules transformed.

Command: `npm --prefix D:\PrimePay\frontend audit`

Result: PASS — exit 0; 0 vulnerabilities across all dependencies.

Command: `npm --prefix D:\PrimePay\frontend audit --omit=dev`

Result: PASS — exit 0; 0 production dependency vulnerabilities.

## Environment blockers

- Docker executable was unavailable, so Docker Compose could not be executed.
- No Razorpay merchant account or TEST/Live keys were supplied.
- No payout, BBPS or other provider credentials/contracts were supplied.
- No MySQL server was available in the tool environment when initial build validation ran; later runtime evidence must be retained by the owner when running the clean database procedure.

## Not claimed

No live payment, capture, refund, settlement, payout or bill transaction is claimed as passed. External provider acceptance requires credentials and manual/Test Mode execution.
