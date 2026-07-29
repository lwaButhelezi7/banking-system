package com.lwandiso.banking.service;

import com.lwandiso.banking.dao.AccountDao;
import com.lwandiso.banking.dao.TransactionDao;
import com.lwandiso.banking.exception.InsufficientFundsException;
import com.lwandiso.banking.exception.InvalidAccountException;
import com.lwandiso.banking.exception.InvalidAmountException;
import com.lwandiso.banking.model.Account;
import com.lwandiso.banking.model.Transaction;
import com.lwandiso.banking.model.TransactionType;

import java.math.BigDecimal;
import java.sql.SQLException;

/**
 * Coordinates account operations: applies business rules, updates
 * in-memory state, persists via the DAO layer, and records a
 * transaction for every movement of money.
 *
 * Deliberately kept separate from Account/AccountDao — the model
 * knows nothing about SQL, and the DAO knows nothing about rules
 * like "record a transaction after every deposit". Each class has
 * one job, which is what makes the whole thing testable.
 */
public class BankService {

    private final AccountDao accountDao;
    private final TransactionDao transactionDao;

    public BankService(AccountDao accountDao, TransactionDao transactionDao) {
        this.accountDao = accountDao;
        this.transactionDao = transactionDao;
    }

    public void deposit(String accountNumber, BigDecimal amount)
            throws InvalidAccountException, InvalidAmountException, SQLException {
        Account account = accountDao.findByAccountNumber(accountNumber);
        account.deposit(amount);
        accountDao.updateBalance(account);
        transactionDao.insert(new Transaction(accountNumber, TransactionType.DEPOSIT, amount, account.getBalance()));
    }

    public void withdraw(String accountNumber, BigDecimal amount)
            throws InvalidAccountException, InvalidAmountException, InsufficientFundsException, SQLException {
        Account account = accountDao.findByAccountNumber(accountNumber);
        account.withdraw(amount);
        accountDao.updateBalance(account);
        transactionDao.insert(new Transaction(accountNumber, TransactionType.WITHDRAWAL, amount, account.getBalance()));
    }

    /**
     * Moves money between two accounts. Both legs succeed or both fail —
     * if the withdrawal from the source account fails, the deposit to
     * the destination is never applied.
     */
    public void transfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount)
            throws InvalidAccountException, InvalidAmountException, InsufficientFundsException, SQLException {
        Account from = accountDao.findByAccountNumber(fromAccountNumber);
        Account to = accountDao.findByAccountNumber(toAccountNumber);

        from.withdraw(amount);   // throws before any state changes if funds are insufficient
        to.deposit(amount);

        accountDao.updateBalance(from);
        accountDao.updateBalance(to);

        transactionDao.insert(new Transaction(fromAccountNumber, TransactionType.TRANSFER_OUT, amount, from.getBalance()));
        transactionDao.insert(new Transaction(toAccountNumber, TransactionType.TRANSFER_IN, amount, to.getBalance()));
    }

    public BigDecimal getBalance(String accountNumber) throws InvalidAccountException, SQLException {
        return accountDao.findByAccountNumber(accountNumber).getBalance();
    }
}
