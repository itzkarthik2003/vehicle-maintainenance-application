package com.examly.springapp.exceptions;

public class NoUsersFoundException extends RuntimeException{
	
    public NoUsersFoundException(String message) {
		super(message);
	}
}