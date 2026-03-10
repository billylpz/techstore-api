package com.billy.techstore.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.product.dto.ProductImageDto;
import com.billy.techstore.product.entity.ProductImage;

@Mapper(componentModel = "spring")
public interface ProductImageMapper {

    ProductImageDto toDto(ProductImage image);

    ProductImage toEntity(ProductImageDto dto);

}
