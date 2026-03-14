package com.billy.techstore.product.repository;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.billy.techstore.product.entity.Product;
import com.billy.techstore.shared.repository.BaseRepository;

public interface ProductRepository  extends BaseRepository<Product>{


 Page<Product> findByNameContainingIgnoreCase(String name,Pageable pageable );
}
