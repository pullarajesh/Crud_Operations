package com.spring.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalRepository {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public Map<String, String> exceptions(MethodArgumentNotValidException ex){
		Map<String, String> message=new HashMap<String, String>();
		
		ex.getBindingResult().getFieldErrors().forEach(error->{
			message.put(error.getField(), error.getDefaultMessage());
		});
		return message;
	}
	
}
