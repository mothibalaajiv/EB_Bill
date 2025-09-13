package com.wipro.eb.util;

public class InvalidUnitException extends Exception {
    
    // No-arg constructor
    public InvalidUnitException() {
        super("Invalid unit value!");
    }

    // Constructor with custom message
    public InvalidUnitException(String message) {
        super(message);
    }
}
