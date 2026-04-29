package org.example.rider.exceptions;

public class RiderAlreadyExistsException extends RuntimeException{
    public RiderAlreadyExistsException(String message){
        super(message);
    }
}
