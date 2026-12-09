package com.abhi.hospital_management.exception;

import java.time.Instant;import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	private static final Logger log =
	        LoggerFactory.getLogger(GlobalExceptionHandler.class);

	//RESOURCE NOT FOUND : 404
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(
			ResourceNotFoundException ex,
			HttpServletRequest request
			){
		ApiError error = new ApiError(
				Instant.now(),
				404,
				"Not Found",
				ex.getMessage(),
				request.getRequestURI(),
				Map.of()
				);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	// VALIDATION: 400
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleValidation(
			MethodArgumentNotValidException ex,
			HttpServletRequest request){
		   
		Map<String , String> errors = new LinkedHashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(fieldError -> 
		errors.put(fieldError.getField() , fieldError.getDefaultMessage()));
		
		ApiError error = new ApiError(
                Instant.now(),
                400,
                "Bad Request",
                "Validation failed",
                request.getRequestURI(),
                errors
        );

        return ResponseEntity.badRequest().body(error);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> handleGeneral(
	        Exception ex,
	        HttpServletRequest request) {

	    log.error("Unexpected error at {}",
	            request.getRequestURI(), ex);

	    ApiError error = new ApiError(
	            Instant.now(),
	            500,
	            "Internal Server Error",
	            "An Unexpected error occurred",
	            request.getRequestURI(),
	            Map.of()
	    );

	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(error);
	}
	
	//CONFLICT ERROR:409
	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ApiError> handleConflict(
			ConflictException ex,
			HttpServletRequest request
			){
		ApiError error = new ApiError(
				Instant.now(),
				409,
				"Conflict",
				ex.getMessage(),
				request.getRequestURI(),
				Map.of()
				);
		
		
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(error);
	}
	
	
}
