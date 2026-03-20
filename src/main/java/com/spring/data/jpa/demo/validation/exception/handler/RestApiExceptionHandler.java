package com.spring.data.jpa.demo.validation.exception.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.spring.data.jpa.demo.enumeration.validation.data.ErrorCode;
import com.spring.data.jpa.demo.model.api.error.ApiError;
import com.spring.data.jpa.demo.validation.exception.DataNotFoundException;
import com.spring.data.jpa.demo.validation.exception.ValidationException;

import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;

@Slf4j
@RestControllerAdvice
public class RestApiExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler({DataNotFoundException.class})
	public ResponseEntity<Object> dataNotFoundExceptionHandler(DataNotFoundException e, WebRequest request){
		
		String error = e.getMessage();
		
		ApiError apiError = new ApiError(HttpStatus.NOT_FOUND, e.getLocalizedMessage(), ErrorCode.DATA_NOT_FOUND.toString(), error);
		
		return new ResponseEntity<Object> (apiError, new HttpHeaders(), apiError.getStatus());
		
	}
	@ExceptionHandler({MethodArgumentTypeMismatchException.class})
	public ResponseEntity<Object> methodArgumentTypeMismatch(MethodArgumentTypeMismatchException e , WebRequest request){
		
		String error = e.getName() + " should be type of " + e.getRequiredType().getName();
		
		ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST, e.getLocalizedMessage(), ErrorCode.INVALID_PARAMETER_TYPE.toString(), error);
		
		return new ResponseEntity<Object> (apiError, new HttpHeaders(), apiError.getStatus());
	}
	@ExceptionHandler({ValidationException.class})
	public ResponseEntity<Object> validationExceptionHandler(ValidationException e, WebRequest request){
		log.info("Validation Exception.");
		List<String> errors = new ArrayList<>();
		for(ObjectError err : e.getErrors()) {
			errors.add(err.getDefaultMessage());
		}
		
		ApiError apiError = new ApiError(HttpStatus.BAD_REQUEST, e.getLocalizedMessage(), ErrorCode.INVALID_VALIDATION.toString(), errors);
		
		return new ResponseEntity<Object> (apiError, new HttpHeaders(), apiError.getStatus());
	}
}
