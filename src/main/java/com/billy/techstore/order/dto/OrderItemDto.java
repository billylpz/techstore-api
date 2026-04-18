package com.billy.techstore.order.dto;

import com.billy.techstore.product.dto.ProductDto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemDto {
    @NotNull
    private ProductDto product;

    @Min(10)
    private Double price;

    @Min(1)
    private Integer quantity;

    @Min(10)
    private Double subTotalAmount;
}
