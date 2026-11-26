CREATE TABLE users (
 id BINARY(16) PRIMARY KEY, full_name VARCHAR(120) NOT NULL, email VARCHAR(254) NOT NULL UNIQUE,
 password_hash VARCHAR(100) NOT NULL, role VARCHAR(24) NOT NULL, status VARCHAR(16) NOT NULL DEFAULT 'ACTIVE',
 parent_id BINARY(16) NULL, business_name VARCHAR(160) NULL, created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
 updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
 CONSTRAINT fk_user_parent FOREIGN KEY(parent_id) REFERENCES users(id), INDEX idx_user_role_status(role,status), INDEX idx_user_parent(parent_id)
);
CREATE TABLE wallets (
 id BINARY(16) PRIMARY KEY, owner_id BINARY(16) NOT NULL, wallet_type VARCHAR(16) NOT NULL, currency CHAR(3) NOT NULL DEFAULT 'INR',
 available_balance DECIMAL(19,2) NOT NULL DEFAULT 0.00, status VARCHAR(16) NOT NULL DEFAULT 'ACTIVE', version BIGINT NOT NULL DEFAULT 0,
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), UNIQUE KEY uq_wallet_owner_type(owner_id,wallet_type),
 CONSTRAINT fk_wallet_owner FOREIGN KEY(owner_id) REFERENCES users(id), CONSTRAINT ck_wallet_balance CHECK(available_balance >= 0)
);
CREATE TABLE wallet_ledger (
 id BINARY(16) PRIMARY KEY, wallet_id BINARY(16) NOT NULL, direction VARCHAR(8) NOT NULL, amount DECIMAL(19,2) NOT NULL,
 opening_balance DECIMAL(19,2) NOT NULL, closing_balance DECIMAL(19,2) NOT NULL, reference_type VARCHAR(40) NOT NULL,
 reference_id VARCHAR(100) NOT NULL, description VARCHAR(240) NOT NULL, actor VARCHAR(120) NOT NULL,
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), UNIQUE KEY uq_ledger_business_ref(wallet_id,reference_type,reference_id),
 INDEX idx_ledger_wallet_created(wallet_id,created_at), CONSTRAINT fk_ledger_wallet FOREIGN KEY(wallet_id) REFERENCES wallets(id),
 CONSTRAINT ck_ledger_amount CHECK(amount > 0)
);
CREATE TABLE payments (
 id BINARY(16) PRIMARY KEY, internal_reference VARCHAR(40) NOT NULL UNIQUE, user_id BINARY(16) NOT NULL, wallet_id BINARY(16) NOT NULL,
 idempotency_key VARCHAR(100) NOT NULL, amount DECIMAL(19,2) NOT NULL, currency CHAR(3) NOT NULL DEFAULT 'INR',
 gateway VARCHAR(20) NOT NULL DEFAULT 'RAZORPAY', gateway_order_id VARCHAR(80) NULL UNIQUE, gateway_payment_id VARCHAR(80) NULL UNIQUE,
 status VARCHAR(24) NOT NULL, purpose VARCHAR(30) NOT NULL DEFAULT 'WALLET_TOPUP', failure_code VARCHAR(80) NULL,
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), updated_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
 UNIQUE KEY uq_payment_user_idempotency(user_id,idempotency_key), INDEX idx_payment_user_created(user_id,created_at), INDEX idx_payment_status_created(status,created_at),
 CONSTRAINT fk_payment_user FOREIGN KEY(user_id) REFERENCES users(id), CONSTRAINT fk_payment_wallet FOREIGN KEY(wallet_id) REFERENCES wallets(id),
 CONSTRAINT ck_payment_amount CHECK(amount > 0)
);
CREATE TABLE refresh_tokens (
 id BINARY(16) PRIMARY KEY, user_id BINARY(16) NOT NULL, token_hash CHAR(64) NOT NULL UNIQUE, expires_at TIMESTAMP(6) NOT NULL,
 revoked_at TIMESTAMP(6) NULL, created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), INDEX idx_refresh_user(user_id),
 CONSTRAINT fk_refresh_user FOREIGN KEY(user_id) REFERENCES users(id)
);
CREATE TABLE webhook_inbox (
 id BINARY(16) PRIMARY KEY, provider VARCHAR(30) NOT NULL, event_id VARCHAR(100) NOT NULL, event_type VARCHAR(80) NOT NULL,
 payload MEDIUMTEXT NOT NULL, processing_status VARCHAR(16) NOT NULL DEFAULT 'RECEIVED', attempts INT NOT NULL DEFAULT 0,
 received_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), processed_at TIMESTAMP(6) NULL, last_error VARCHAR(300) NULL,
 UNIQUE KEY uq_webhook_provider_event(provider,event_id), INDEX idx_webhook_status_received(processing_status,received_at)
);
CREATE TABLE refunds (
 id BINARY(16) PRIMARY KEY, payment_id BINARY(16) NOT NULL, idempotency_key VARCHAR(100) NOT NULL, gateway_refund_id VARCHAR(80) NULL UNIQUE,
 amount DECIMAL(19,2) NOT NULL, reason VARCHAR(240) NOT NULL, status VARCHAR(20) NOT NULL,
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), UNIQUE KEY uq_refund_payment_idempotency(payment_id,idempotency_key),
 CONSTRAINT fk_refund_payment FOREIGN KEY(payment_id) REFERENCES payments(id), CONSTRAINT ck_refund_amount CHECK(amount > 0)
);
CREATE TABLE commission_rules (
 id BINARY(16) PRIMARY KEY, version INT NOT NULL, beneficiary_role VARCHAR(24) NOT NULL, transaction_type VARCHAR(32) NOT NULL,
 rule_type VARCHAR(8) NOT NULL, value DECIMAL(12,4) NOT NULL, effective_from TIMESTAMP(6) NOT NULL, effective_to TIMESTAMP(6) NULL,
 active BOOLEAN NOT NULL DEFAULT FALSE, created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), UNIQUE KEY uq_commission_version(version)
);
CREATE TABLE commission_entries (
 id BINARY(16) PRIMARY KEY, beneficiary_id BINARY(16) NOT NULL, originating_reference VARCHAR(40) NOT NULL,
 rule_version INT NOT NULL, input_amount DECIMAL(19,2) NOT NULL, amount DECIMAL(19,2) NOT NULL, status VARCHAR(16) NOT NULL,
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), UNIQUE KEY uq_commission_ref_beneficiary(originating_reference,beneficiary_id),
 CONSTRAINT fk_commission_beneficiary FOREIGN KEY(beneficiary_id) REFERENCES users(id)
);
CREATE TABLE notifications (
 id BINARY(16) PRIMARY KEY, user_id BINARY(16) NOT NULL, title VARCHAR(120) NOT NULL, message VARCHAR(500) NOT NULL,
 read_at TIMESTAMP(6) NULL, created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), INDEX idx_notification_user_created(user_id,created_at),
 CONSTRAINT fk_notification_user FOREIGN KEY(user_id) REFERENCES users(id)
);
CREATE TABLE support_tickets (
 id BINARY(16) PRIMARY KEY, user_id BINARY(16) NOT NULL, subject VARCHAR(160) NOT NULL, message TEXT NOT NULL,
 status VARCHAR(20) NOT NULL DEFAULT 'OPEN', created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
 CONSTRAINT fk_support_user FOREIGN KEY(user_id) REFERENCES users(id), INDEX idx_support_user_created(user_id,created_at)
);
CREATE TABLE beneficiaries (
 id BINARY(16) PRIMARY KEY, user_id BINARY(16) NOT NULL, display_name VARCHAR(120) NOT NULL, account_last4 CHAR(4) NOT NULL,
 encrypted_account VARBINARY(512) NULL, status VARCHAR(20) NOT NULL DEFAULT 'PENDING_VERIFICATION', created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
 CONSTRAINT fk_beneficiary_user FOREIGN KEY(user_id) REFERENCES users(id), INDEX idx_beneficiary_user(user_id)
);
CREATE TABLE audit_log (
 id BINARY(16) PRIMARY KEY, actor VARCHAR(120) NOT NULL, action VARCHAR(80) NOT NULL, entity_type VARCHAR(80) NOT NULL,
 entity_id VARCHAR(100) NULL, safe_metadata VARCHAR(500) NULL, created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), INDEX idx_audit_created(created_at)
);
