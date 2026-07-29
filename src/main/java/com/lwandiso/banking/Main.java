package com.lwandiso.banking;

import com.lwandiso.banking.dao.AccountDao;
import com.lwandiso.banking.dao.TransactionDao;
import com.lwandiso.banking.exception.InsufficientFundsException;
import com.lwandiso.banking.exception.InvalidAccountException;
import com.lwandiso.banking.exception.InvalidAmountException;
import com.lwandiso.banking.model.Transaction;
import com.lwandiso.banking.service.BankService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * Simple menu-driven entry point. Kept intentionally thin — all real
 * logic lives in BankService so it can be unit tested without a
 * console attached.
 */
public class Main {

    public static void main(String[] args) {
        BankService bankService = new BankService(new AccountDao(), new TransactionDao());
        TransactionDao transactionDao = new TransactionDao();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Account number: ");
                        String acc = scanner.nextLine().trim();
                        System.out.print("Amount to deposit: ");
                        BigDecimal amt = new BigDecimal(scanner.nextLine().trim());
                        bankService.deposit(acc, amt);
                        System.out.println("Deposit successful. New balance: " + bankService.getBalance(acc));
                    }
                    case "2" -> {
                        System.out.print("Account number: ");
                        String acc = scanner.nextLine().trim();
                        System.out.print("Amount to withdraw: ");
                        BigDecimal amt = new BigDecimal(scanner.nextLine().trim());
                        bankService.withdraw(acc, amt);
                        System.out.println("Withdrawal successful. New balance: " + bankService.getBalance(acc));
                    }
                    case "3" -> {
                        System.out.print("From account: ");
                        String from = scanner.nextLine().trim();
                        System.out.print("To account: ");
                        String to = scanner.nextLine().trim();
                        System.out.print("Amount to transfer: ");
                        BigDecimal amt = new BigDecimal(scanner.nextLine().trim());
                        bankService.transfer(from, to, amt);
                        System.out.println("Transfer successful.");
                    }
                    case "4" -> {
                        System.out.print("Account number: ");
                        String acc = scanner.nextLine().trim();
                        System.out.println("Balance: " + bankService.getBalance(acc));
                    }
                    case "5" -> {
                        System.out.print("Account number: ");
                        String acc = scanner.nextLine().trim();
                        List<Transaction> history = transactionDao.findByAccountNumber(acc);
                        if (history.isEmpty()) {
                            System.out.println("No transactions found.");
                        }
                        history.forEach(System.out::println);
                    }
                    case "0" -> {
                        running = false;
                        System.out.println("Goodbye.");
                    }
                    default -> System.out.println("Invalid choice, try again.");
                }
            } catch (InsufficientFundsException | InvalidAccountException | InvalidAmountException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("""

            ===== Banking System =====
            1. Deposit
            2. Withdraw
            3. Transfer
            4. Check balance
            5. Transaction history
            0. Exit
            Choose an option:""");
    }
}
