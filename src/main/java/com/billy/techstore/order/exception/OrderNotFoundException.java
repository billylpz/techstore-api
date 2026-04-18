package com.billy.techstore.order.exception;

import com.billy.techstore.shared.exception.EntityNotFoundException;

public class OrderNotFoundException extends EntityNotFoundException {
    public OrderNotFoundException() {
        super("Order not found");
    }
}
