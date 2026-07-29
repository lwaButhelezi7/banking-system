package com.lwandiso.banking.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * An immutable record of a single movement of money on an account.
 * Every deposit, withdrawal, and transfer leg creates one of these,
 * giving the system a full audit trail.
 */
public class Transaction {

    private final long id;
    private final String accountNumber;
    private final TransactionType type;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final LocalDateTime timestamp;

    /** Used when creating a new transaction before it has a DB-assigned id. */
    public Transaction(String accountNumber, TransactionType type, BigDecimal amount, BigDecimal balanceAfter) {
        this(-1, accountNumber, type, amount, balanceAfter, LocalDateTime.now());
    }

    /** Used when hydrating a transaction that already exists in the database. */
    public Transaction(long id, String accountNumber, TransactionType type, BigDecimal amount,
                        BigDecimal balanceAfter, LocalDateTime timestamp) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.timestamp = timestamp;
    }

    public long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-13s %-10s amount=%-10s balanceAfter=%s",
            timestamp, accountNumber, type, amount, balanceAfter);
    }
}
