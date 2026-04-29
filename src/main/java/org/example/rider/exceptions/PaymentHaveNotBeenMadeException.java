package org.example.rider.exceptions;

public class PaymentHaveNotBeenMadeException extends RuntimeException {
    public PaymentHaveNotBeenMadeException(String message) {
        super(message);
    }
}
