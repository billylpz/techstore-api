package com.billy.techstore.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.billy.techstore.product.entity.ProductImage;

public interface ProductImageRepository extends JpaRepository<ProductImage,Long>{
    void deleteByPublicId(String publicId);
    boolean existsByPublicId(String publicId);
} 
