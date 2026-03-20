package com.spring.data.jpa.demo.model.api.error;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ApiError {

	private HttpStatus status;
	private String errorCode;
	private String errorMessage;
	private List<String> errors;
	
	public ApiError(HttpStatus status, String errorMessage, String errorCode, List<String> errors) {
		
		this.status = status;
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.errors = errors;
		
	}
	
	public ApiError(HttpStatus status, String errorMessage, String errorCode, String error) {
		
		this.status = status;
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
		this.errors = Arrays.asList(error);
		
	}

}
