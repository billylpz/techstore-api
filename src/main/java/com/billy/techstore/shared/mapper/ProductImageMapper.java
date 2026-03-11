package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.product.dto.ProductImageDto;
import com.billy.techstore.product.entity.ProductImage;

@Mapper(componentModel = "spring")
public interface ProductImageMapper extends   BaseMapper<ProductImage,ProductImageDto>{


}
