package org.example.rider.exceptions;

public class CustomerBalanceIsZeroException extends RuntimeException {
    public CustomerBalanceIsZeroException(String message) {
        super(message);
    }
}
