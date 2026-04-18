package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.order.dto.OrderItemDto;
import com.billy.techstore.order.entity.OrderItem;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface OrderItemMapper {
    OrderItemDto toDto(OrderItem entity);
    OrderItem toEntity(OrderItemDto dto);
}
