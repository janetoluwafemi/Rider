package org.example.rider.exceptions;

public class IncorrectAccountNumberException extends RuntimeException {
    public IncorrectAccountNumberException(String message) {
        super(message);
    }
}
