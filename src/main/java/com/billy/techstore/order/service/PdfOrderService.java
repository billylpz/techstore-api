package com.billy.techstore.order.service;

import com.billy.techstore.order.dto.OrderDto;

public interface PdfOrderService {
    byte[] generateOrderPdf(OrderDto order);

}
