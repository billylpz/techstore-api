package com.billy.techstore.product.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.service.ProductService;
import com.billy.techstore.shared.controller.BaseController;

@RestController
@RequestMapping("/api/products")
public class ProductController extends BaseController<ProductDto, ProductService>{

    public ProductController(ProductService service) {
        super(service);
    }


    
}
