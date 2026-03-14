package com.billy.techstore.product.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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


     @GetMapping("/by-term")
    public ResponseEntity<?> getPageAllByName(@PageableDefault(page = 0, size = 10) Pageable pageable, @RequestParam String term) {
        return ResponseEntity.ok(service.findByNameContainingIgnoreCase(term, pageable));
    }
}
