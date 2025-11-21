package com.alex.project.financialanaliticsauthservice.exception;


import org.springframework.http.HttpStatus;

public class UserAlreadyExistException extends UserException {
    public UserAlreadyExistException(String message) {
        super(message);
    }

    @Override
    public HttpStatus getHttpStatus() {
        return HttpStatus.CONFLICT;
    }
}
