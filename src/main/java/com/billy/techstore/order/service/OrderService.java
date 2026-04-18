package com.billy.techstore.order.service;

import org.springframework.data.domain.Pageable;
import com.billy.techstore.order.dto.OrderDto;
import com.billy.techstore.shared.dto.PageResponseDto;

public interface OrderService {
    PageResponseDto<OrderDto> findAllPageByUserId(Pageable pageable);

    OrderDto findById(Long id);

    OrderDto save(OrderDto dto);

    byte[] generateOrderPdf(Long orderId);
}
