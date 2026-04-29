package org.example.rider.exceptions;

public class WrongDestinationException extends RuntimeException {
    public WrongDestinationException(String message) {
        super(message);
    }
}
