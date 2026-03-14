package com.billy.techstore.shared.exception;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class DuplicateEntityException extends ResponseStatusException{

    public DuplicateEntityException(String entityName, String fieldName) {
        super(HttpStatus.BAD_REQUEST, String.format("%s con nombre '%s' ya existe!",entityName,fieldName));
    }

}
