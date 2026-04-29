package org.example.rider.exceptions;

public class TooYoungToDriveACustomerException extends RuntimeException {
    public TooYoungToDriveACustomerException(String message) {
        super(message);
    }
}
