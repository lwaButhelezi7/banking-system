package com.lwandiso.banking.model;

import com.lwandiso.banking.exception.InsufficientFundsException;
import com.lwandiso.banking.exception.InvalidAmountException;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Represents a bank account belonging to a customer.
 *
 * Money is modelled with BigDecimal rather than double — floating point
 * types lose precision on decimal arithmetic, which is unacceptable for
 * anything involving currency.
 */
public class Account {

    private final String accountNumber;
    private final int customerId;
    private final AccountType type;
    private BigDecimal balance;

    public Account(String accountNumber, int customerId, AccountType type, BigDecimal openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be blank");
        }
        if (openingBalance == null || openingBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.type = Objects.requireNonNull(type, "Account type is required");
        this.balance = openingBalance;
    }

    public void deposit(BigDecimal amount) throws InvalidAmountException {
        validateAmount(amount);
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) throws InvalidAmountException, InsufficientFundsException {
        validateAmount(amount);
        if (amount.compareTo(this.balance) > 0) {
            throw new InsufficientFundsException(
                "Insufficient funds in account " + accountNumber +
                ": balance is " + balance + ", tried to withdraw " + amount
            );
        }
        this.balance = this.balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) throws InvalidAmountException {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero, got: " + amount);
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public AccountType getType() {
        return type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    /** Only the DAO layer should use this when hydrating an Account from the database. */
    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{accountNumber='" + accountNumber + "', type=" + type + ", balance=" + balance + "}";
    }
}
