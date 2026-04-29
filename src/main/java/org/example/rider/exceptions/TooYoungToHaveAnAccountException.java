package org.example.rider.exceptions;

public class TooYoungToHaveAnAccountException extends RuntimeException {
  public TooYoungToHaveAnAccountException(String message) {
    super(message);
  }
}
