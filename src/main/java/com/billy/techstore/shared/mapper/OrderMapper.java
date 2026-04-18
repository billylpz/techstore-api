package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.order.dto.OrderDto;
import com.billy.techstore.order.entity.Order;

@Mapper(componentModel = "spring", uses = {OrderItemMapper.class, UserMapper.class})
public interface OrderMapper{
    OrderDto toDto(Order entity);
    Order toEntity(OrderDto dto);
}
