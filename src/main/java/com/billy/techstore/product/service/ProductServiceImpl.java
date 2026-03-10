package com.billy.techstore.product.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.exception.BrandNotFoundException;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.exception.CategoryNotFoundException;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.mapper.ProductMapper;
import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.exception.ProductNotFoundException;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.shared.dto.PageResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repository;
    private final ProductMapper mapper;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;

    @Override
    public PageResponse<ProductDto> findAll(Pageable pageable) {
        Page<ProductDto> page = this.repository.findAll(pageable)
                .map(product -> this.mapper.toDto(product));

        return new PageResponse<>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    public PageResponse<ProductDto> findAllActive(Pageable pageable) {
        Page<ProductDto> page = this.repository.findByActiveTrue(pageable)
                .map(product -> this.mapper.toDto(product));

        return new PageResponse<>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    public ProductDto findById(Long id) {
        return this.repository.findById(id)
                .map(product -> this.mapper.toDto(product))
                .orElseThrow(() -> new ProductNotFoundException());
    }

    @Override
    public ProductDto save(ProductDto dto) {
        // buscamos la category y la asignamos
        Category category = this.categoryRepository.findById(dto.getCategory().getId())
                .orElseThrow(() -> new CategoryNotFoundException());

        // buscamos la brand y la asignamos
        Brand brand = this.brandRepository.findById(dto.getBrand().getId())
                .orElseThrow(() -> new BrandNotFoundException());

        Product product = this.mapper.toEntity(dto);
        product.setCategory(category);
        product.setBrand(brand);

        return this.mapper.toDto(this.repository.save(product));
    }

    @Override
    public ProductDto update(ProductDto dto, Long id) {
        Product productDb = this.repository.findById(id).orElseThrow(() -> new ProductNotFoundException());

        productDb.setName(dto.getName());
        productDb.setDescription(dto.getDescription());
        productDb.setPrice(dto.getPrice());
        productDb.setStock(dto.getStock());
        productDb.setUpdatedAt(LocalDateTime.now());
        // imagen

        // buscamos la category y la asignamos
        Category category = this.categoryRepository.findById(dto.getCategory().getId())
                .orElseThrow(() -> new CategoryNotFoundException());
        productDb.setCategory(category);

        // buscamos la brand y la asignamos
        Brand brand = this.brandRepository.findById(dto.getBrand().getId())
                .orElseThrow(() -> new BrandNotFoundException());
        productDb.setBrand(brand);

        return this.mapper.toDto(this.repository.save(productDb));

    }

    @Override
    public void delete(Long id) {
        Product productDb = this.repository.findById(id).orElseThrow(() -> new ProductNotFoundException());
        productDb.setActive(false);
        productDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(productDb);
    }

    @Override
    public void activate(Long id) {
        Product productDb = this.repository.findById(id).orElseThrow(() -> new ProductNotFoundException());
        productDb.setActive(true);
        productDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(productDb);
    }

}
