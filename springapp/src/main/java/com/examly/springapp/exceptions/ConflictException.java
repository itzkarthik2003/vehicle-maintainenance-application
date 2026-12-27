package com.examly.springapp.exceptions;

public class ConflictException extends RuntimeException {
    
    public ConflictException(String message) {
        super(message);
    }
}