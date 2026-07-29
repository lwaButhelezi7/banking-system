package com.lwandiso.banking.exception;

/**
 * Thrown when an operation references an account number that
 * does not exist, or an account in an invalid state.
 */
public class InvalidAccountException extends Exception {

    public InvalidAccountException(String message) {
        super(message);
    }
}
