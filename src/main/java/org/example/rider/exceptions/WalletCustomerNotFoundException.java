package org.example.rider.exceptions;

public class WalletCustomerNotFoundException extends RuntimeException {
    public WalletCustomerNotFoundException(String message) {
        super(message);
    }
}
