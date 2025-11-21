package com.alex.project.financialanaliticsauthservice.exception;

import org.springframework.http.HttpStatus;

public abstract class UserException extends RuntimeException {
    public UserException(String message) {
        super(message);
    }

    public abstract HttpStatus getHttpStatus();
}
