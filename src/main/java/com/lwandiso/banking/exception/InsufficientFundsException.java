package com.lwandiso.banking.exception;

/**
 * Thrown when a withdrawal or transfer is attempted that would
 * take an account balance below zero.
 */
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
