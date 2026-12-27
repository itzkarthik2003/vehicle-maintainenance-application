package com.examly.springapp.exceptions;

public class ServiceNotFoundException extends RuntimeException {

	public ServiceNotFoundException(String message) {
		super(message);
	}
}