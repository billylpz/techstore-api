package com.billy.techstore.product.service;



import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.shared.interfaces.CommonService;

public interface ProductService extends CommonService<ProductDto>{
    ProductDto saveWithImages(ProductDto dto, List<MultipartFile>  files);
    ProductDto updateWithImages(ProductDto dto, List<MultipartFile>  files, Long id);
    void deleteProductImage(String publicId);
    
}
