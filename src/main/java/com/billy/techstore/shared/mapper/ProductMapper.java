package com.billy.techstore.shared.mapper;



import org.mapstruct.Mapper;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.entity.Product;

@Mapper(componentModel = "spring", uses = { CategoryMapper.class, BrandMapper.class, ProductImageMapper.class })
public interface ProductMapper extends BaseMapper<Product,ProductDto>{


}
