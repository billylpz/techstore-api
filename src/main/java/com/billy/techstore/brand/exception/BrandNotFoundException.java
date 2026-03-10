package com.billy.techstore.brand.exception;


import com.billy.techstore.shared.exception.EntityNotFoundException;

public class BrandNotFoundException extends EntityNotFoundException{

    public BrandNotFoundException() {
        super("Brand not found");

    }

}
