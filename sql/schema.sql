-- Run this in the Supabase SQL Editor (Project -> SQL Editor -> New query)
-- Supabase already provides the 'postgres' database, so no CREATE DATABASE needed.

CREATE TABLE IF NOT EXISTS customers (
    id SERIAL PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS accounts (
    account_number VARCHAR(20) PRIMARY KEY,
    customer_id INT NOT NULL REFERENCES customers(id),
    type VARCHAR(20) NOT NULL,
    balance NUMERIC(15, 2) NOT NULL DEFAULT 0.00
);

CREATE TABLE IF NOT EXISTS transactions (
    id BIGSERIAL PRIMARY KEY,
    account_number VARCHAR(20) NOT NULL REFERENCES accounts(account_number),
    type VARCHAR(20) NOT NULL,
    amount NUMERIC(15, 2) NOT NULL,
    balance_after NUMERIC(15, 2) NOT NULL,
    occurred_at TIMESTAMP NOT NULL
);

-- Sample seed data for testing
INSERT INTO customers (full_name, email) VALUES ('Jane Doe', 'jane.doe@example.com');
INSERT INTO accounts (account_number, customer_id, type, balance) VALUES ('ACC1001', 1, 'SAVINGS', 500.00);
