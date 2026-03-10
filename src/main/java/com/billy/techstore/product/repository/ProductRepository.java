package com.billy.techstore.product.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.billy.techstore.product.entity.Product;

public interface ProductRepository  extends JpaRepository<Product,Long>{
 Page<Product> findByActiveTrue(Pageable pageable);
}
