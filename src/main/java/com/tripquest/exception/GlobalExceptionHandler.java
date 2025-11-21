package com.tripquest.exception;

import com.tripquest.dto.ErrorDetails;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorDetails> handleResourceNotFoundException(ResourceNotFoundException ex, WebRequest webRequest) {
		ErrorDetails errorDetails = new ErrorDetails(
				Instant.now(),
				ex.getMessage(),
				"Resource Not Found",
				webRequest.getDescription(false).replace("uri=", "")
		);
		return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorDetails> handleBadRequestException(BadRequestException ex, WebRequest webRequest) {
		ErrorDetails errorDetails = new ErrorDetails(
				Instant.now(),
				ex.getMessage(),
				"Bad Request",
				webRequest.getDescription(false).replace("uri=", "")
		);
		return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<ErrorDetails> handleUnauthorizedException(UnauthorizedException ex, WebRequest webRequest) {
		ErrorDetails errorDetails = new ErrorDetails(
				Instant.now(),
				ex.getMessage(),
				"Forbidden",
				webRequest.getDescription(false).replace("uri=", "")
		);
		return new ResponseEntity<>(errorDetails, HttpStatus.FORBIDDEN);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, WebRequest webRequest) {
		Map<String, String> errors = new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(error ->
				errors.put(error.getField(), error.getDefaultMessage())
		);
		
		ErrorDetails errorDetails = new ErrorDetails(
				Instant.now(),
				"Validation Failed",
				errors.toString(),
				webRequest.getDescription(false).replace("uri=", "")
		);
		return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails> handleGlobalException(Exception ex, WebRequest webRequest) {
		ErrorDetails errorDetails = new ErrorDetails(
				Instant.now(),
				ex.getMessage(),
				"Internal Server Error",
				webRequest.getDescription(false).replace("uri=", "")
		);
		return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}