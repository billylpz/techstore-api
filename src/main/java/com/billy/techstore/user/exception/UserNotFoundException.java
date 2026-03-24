package com.billy.techstore.user.exception;

import com.billy.techstore.shared.exception.EntityNotFoundException;

public class UserNotFoundException extends EntityNotFoundException{

    public UserNotFoundException() {
        super("Usuario no encontrado");
    }

}
