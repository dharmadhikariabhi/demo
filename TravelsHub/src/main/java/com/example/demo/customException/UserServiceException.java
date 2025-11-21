package com.example.demo.customException;

import org.springframework.http.HttpStatus;

public class UserServiceException extends RuntimeException {
	private String errorMessage;
    private HttpStatus httpStatus;


    public String getErrorMessage() {
        return errorMessage;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public UserServiceException(String errorMessage, HttpStatus httpStatus) {
        this.errorMessage = errorMessage;
        this.httpStatus = httpStatus;
    }

    @Override
    public String getMessage() {
        return errorMessage;
    }
}
