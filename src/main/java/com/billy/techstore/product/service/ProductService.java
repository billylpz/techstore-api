package com.billy.techstore.product.service;


import org.springframework.data.domain.Pageable;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.interfaces.CommonService;

public interface ProductService extends CommonService<ProductDto>{
    PageResponseDto<ProductDto> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
