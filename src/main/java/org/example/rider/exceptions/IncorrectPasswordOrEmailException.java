package org.example.rider.exceptions;

public class IncorrectPasswordOrEmailException extends RuntimeException {
    public IncorrectPasswordOrEmailException(String message) {
        super(message);
    }
}
