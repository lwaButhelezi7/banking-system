package com.lwandiso.banking.exception;

/**
 * Thrown when a monetary amount supplied to an operation is
 * invalid — e.g. zero, negative, or exceeding allowed limits.
 */
public class InvalidAmountException extends Exception {

    public InvalidAmountException(String message) {
        super(message);
    }
}
