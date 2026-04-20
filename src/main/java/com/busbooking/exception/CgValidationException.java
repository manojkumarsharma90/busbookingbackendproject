package com.busbooking.exception;

import java.util.Collections;
import java.util.List;

import org.springframework.validation.FieldError;

public class CgValidationException extends RuntimeException {

	private final List<FieldError> errors;
	
	public CgValidationException(String message) {
		super(message);
		this.errors=Collections.emptyList();
		
	}

	public CgValidationException(List<FieldError> errors) {
		super();
		this.errors = errors;
	}

	public List<FieldError> getErrors() {
		return errors;
	}
	
	
	

}
