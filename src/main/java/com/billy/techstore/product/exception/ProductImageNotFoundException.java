package com.billy.techstore.product.exception;

import com.billy.techstore.shared.exception.EntityNotFoundException;

public class ProductImageNotFoundException extends EntityNotFoundException{

    public ProductImageNotFoundException() {
        super("Product image not found");
    }

}
