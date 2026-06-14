package com.company.realtimechat.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.company.realtimechat.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse> handleUserAlreadyExists(
            UserAlreadyExistsException exception) {

        return new ResponseEntity<>(
                new ApiResponse(
                        exception.getMessage()),
                HttpStatus.CONFLICT);
    }
    
    
    @ExceptionHandler(
            InvalidCredentialsException.class)
    public ResponseEntity<ApiResponse> handleInvalidCredentials(
            InvalidCredentialsException exception) {

        return new ResponseEntity<>(
                new ApiResponse(
                        exception.getMessage()),
                HttpStatus.UNAUTHORIZED);
    }
    
    
    
    @ExceptionHandler(
    		ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFoundException(
    		ResourceNotFoundException exception) {

        return new ResponseEntity<>(
                new ApiResponse(
                        exception.getMessage()),
                HttpStatus.NOT_FOUND);
    }
}