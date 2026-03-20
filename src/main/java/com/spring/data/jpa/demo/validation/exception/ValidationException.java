package com.spring.data.jpa.demo.validation.exception;

import java.util.List;

import org.springframework.validation.ObjectError;

import lombok.Data;

@Data
public class ValidationException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	List<ObjectError> errors;
	public ValidationException(List<ObjectError> errors) {
		this.errors = errors;
	}
	
}
