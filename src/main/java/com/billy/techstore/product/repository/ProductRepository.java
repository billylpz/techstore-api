package com.billy.techstore.product.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

import com.billy.techstore.product.entity.Product;
import com.billy.techstore.shared.repository.BaseRepository;

public interface ProductRepository extends BaseRepository<Product> {

    @Query("SELECT p FROM Product p WHERE (:name IS NULL OR LOWER(p.name) LIKE CONCAT('%',LOWER(:name),'%')) " +
            "AND(:categoryId IS NULL OR p.category.id=:categoryId) "+
            "AND(:brandId IS NULL OR p.brand.id=:brandId) "+
            "AND p.active=TRUE")
    Page<Product> findAllByFilterOnlyActive(String name, Long categoryId, Long brandId, Pageable pageable);

    List<Product> findByIdIn(List<Long> ids);
}
