package com.billy.techstore.product.service;



import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.interfaces.CommonService;

public interface ProductService extends CommonService<ProductDto>{
    PageResponseDto<ProductDto> findAllByFilterOnlyActive(String name, String categoryId, String brandId, Pageable pageable);
    ProductDto saveWithImages(ProductDto dto, List<MultipartFile>  files);
    ProductDto updateWithImages(ProductDto dto, List<MultipartFile>  files, Long id);
    void deleteProductImage(String publicId);
    
}
