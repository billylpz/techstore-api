package com.billy.techstore.category.exception;


import com.billy.techstore.shared.exception.EntityNotFoundException;

public class CategoryNotFoundException  extends EntityNotFoundException{

    public CategoryNotFoundException() {
        super("Category not found");
    }

}
