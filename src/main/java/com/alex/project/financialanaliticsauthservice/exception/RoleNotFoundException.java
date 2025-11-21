package com.alex.project.financialanaliticsauthservice.exception;

import org.springframework.http.HttpStatus;

public class RoleNotFoundException extends RuntimeException {
    public RoleNotFoundException(String message) {
        super(message);
    }

    public HttpStatus getStatus() {
      return HttpStatus.NOT_FOUND;
    }
}
