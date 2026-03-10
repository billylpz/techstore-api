package com.billy.techstore.brand.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.billy.techstore.brand.entity.Brand;

public interface BrandRepository extends JpaRepository<Brand,Long>{
    Page<Brand> findByActiveTrue(Pageable pageable);
}
