package com.lwandiso.banking.dao;

import com.lwandiso.banking.exception.InvalidAccountException;
import com.lwandiso.banking.model.Account;
import com.lwandiso.banking.model.AccountType;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles all direct database access for Account records.
 * Business logic (validation, whether an operation is allowed) stays
 * out of this class on purpose — that belongs in the service layer.
 */
public class AccountDao {

    public void insert(Account account) throws SQLException {
        String sql = "INSERT INTO accounts (account_number, customer_id, type, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, account.getAccountNumber());
            stmt.setInt(2, account.getCustomerId());
            stmt.setString(3, account.getType().name());
            stmt.setBigDecimal(4, account.getBalance());
            stmt.executeUpdate();
        }
    }

    public Account findByAccountNumber(String accountNumber) throws SQLException, InvalidAccountException {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accountNumber);
            try (ResultSet rs = stmt.executeQuery()) {
                if (!rs.next()) {
                    throw new InvalidAccountException("No account found with number: " + accountNumber);
                }
                return mapRow(rs);
            }
        }
    }

    public List<Account> findByCustomerId(int customerId) throws SQLException {
        String sql = "SELECT * FROM accounts WHERE customer_id = ?";
        List<Account> accounts = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, customerId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    accounts.add(mapRow(rs));
                }
            }
        }
        return accounts;
    }

    /**
     * Persists the current in-memory balance back to the database.
     * Called by the service layer after a deposit/withdraw/transfer
     * has already been validated and applied in memory.
     */
    public void updateBalance(Account account) throws SQLException {
        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBigDecimal(1, account.getBalance());
            stmt.setString(2, account.getAccountNumber());
            stmt.executeUpdate();
        }
    }

    private Account mapRow(ResultSet rs) throws SQLException {
        Account account = new Account(
            rs.getString("account_number"),
            rs.getInt("customer_id"),
            AccountType.valueOf(rs.getString("type")),
            BigDecimal.ZERO // temp opening balance, overwritten below
        );
        account.setBalance(rs.getBigDecimal("balance"));
        return account;
    }
}
