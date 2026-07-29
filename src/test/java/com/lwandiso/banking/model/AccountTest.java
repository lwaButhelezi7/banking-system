package com.lwandiso.banking.model;

import com.lwandiso.banking.exception.InsufficientFundsException;
import com.lwandiso.banking.exception.InvalidAmountException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Account. This is where the money-math bugs hide,
 * so it's the part of the codebase most worth testing thoroughly.
 */
class AccountTest {

    private Account newAccount(String openingBalance) {
        return new Account("ACC1001", 1, AccountType.SAVINGS, new BigDecimal(openingBalance));
    }

    @Test
    void depositIncreasesBalance() throws InvalidAmountException {
        Account account = newAccount("100.00");
        account.deposit(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("150.00"), account.getBalance());
    }

    @Test
    void withdrawDecreasesBalance() throws InvalidAmountException, InsufficientFundsException {
        Account account = newAccount("100.00");
        account.withdraw(new BigDecimal("40.00"));
        assertEquals(new BigDecimal("60.00"), account.getBalance());
    }

    @Test
    void withdrawMoreThanBalanceThrows() {
        Account account = newAccount("100.00");
        assertThrows(InsufficientFundsException.class,
            () -> account.withdraw(new BigDecimal("150.00")));
    }

    @Test
    void depositNegativeAmountThrows() {
        Account account = newAccount("100.00");
        assertThrows(InvalidAmountException.class,
            () -> account.deposit(new BigDecimal("-10.00")));
    }

    @Test
    void depositZeroThrows() {
        Account account = newAccount("100.00");
        assertThrows(InvalidAmountException.class,
            () -> account.deposit(BigDecimal.ZERO));
    }

    @Test
    void negativeOpeningBalanceRejectedByConstructor() {
        assertThrows(IllegalArgumentException.class,
            () -> new Account("ACC1002", 1, AccountType.SAVINGS, new BigDecimal("-5.00")));
    }
}
