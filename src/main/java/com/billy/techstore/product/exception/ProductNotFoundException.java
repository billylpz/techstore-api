package com.billy.techstore.product.exception;

import com.billy.techstore.shared.exception.EntityNotFoundException;

public class ProductNotFoundException extends EntityNotFoundException{

    public ProductNotFoundException() {
        super("Product not found");
    }

}
