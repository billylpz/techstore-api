package com.billy.techstore.shared.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public abstract class EntityNotFoundException extends ResponseStatusException{

    protected EntityNotFoundException(String reason) {
        super(HttpStatus.NOT_FOUND, reason);
    }

}
