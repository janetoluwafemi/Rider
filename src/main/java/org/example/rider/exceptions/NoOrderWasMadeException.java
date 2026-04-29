package org.example.rider.exceptions;

public class NoOrderWasMadeException extends RuntimeException {
    public NoOrderWasMadeException(String message) {
        super(message);
    }
}
