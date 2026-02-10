package com.spring.exception;

public class CustomExceptions extends RuntimeException{

	String message;
	
	public CustomExceptions(String message) {
		super(message);
	}
	
	
	
}
