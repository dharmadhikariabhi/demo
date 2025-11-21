package com.example.demo.GlobalServiceException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.customException.UserServiceException;

@RestControllerAdvice
public class GlobalServiceHandler {

    // Handle UserServiceException globally
    @ExceptionHandler(UserServiceException.class)
    public ResponseEntity<?> handleUserException(UserServiceException ex) {
        return new ResponseEntity<>(ex.getMessage(), ex.getHttpStatus());
    }

}
