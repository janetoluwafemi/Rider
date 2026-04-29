package org.example.rider.exceptions;

public class InvalidBankPinException extends RuntimeException {
    public InvalidBankPinException(String message) {
        super(message);
    }
}
