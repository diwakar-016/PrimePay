CREATE TABLE api_credentials (
 id BINARY(16) PRIMARY KEY, user_id BINARY(16) NOT NULL, name VARCHAR(100) NOT NULL,
 key_prefix VARCHAR(20) NOT NULL, key_hash CHAR(64) NOT NULL UNIQUE, status VARCHAR(16) NOT NULL DEFAULT 'ACTIVE',
 created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6), revoked_at TIMESTAMP(6) NULL,
 CONSTRAINT fk_api_credential_user FOREIGN KEY(user_id) REFERENCES users(id), INDEX idx_api_credential_user(user_id,status)
);
