package com.billy.techstore.product.service;

import java.time.LocalDateTime;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.exception.BrandNotFoundException;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.exception.CategoryNotFoundException;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.exception.ProductNotFoundException;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.shared.exception.DuplicateEntityException;
import com.billy.techstore.shared.mapper.ProductMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;

@Service
public class ProductServiceImpl extends CommonServiceImpl<ProductDto, Product, ProductRepository, ProductMapper>
                implements ProductService {
        private final CategoryRepository categoryRepository;
        private final BrandRepository brandRepository;

        public ProductServiceImpl(ProductRepository repository,
                        ProductMapper mapper,
                        CategoryRepository categoryRepository,
                        BrandRepository brandRepository) {

                super(repository, mapper);
                this.categoryRepository = categoryRepository;
                this.brandRepository = brandRepository;

        }

        @Override
        public ProductDto findById(Long id) {
                return super.findById(id, () -> new ProductNotFoundException());
        }

       

        @Transactional
        @Override
        public ProductDto save(ProductDto dto) {
                Boolean exists = repository.existsByName(dto.getName());

                if (exists) {
                        throw new DuplicateEntityException("Producto", dto.getName());
                }

                // buscamos la category y la asignamos
                Category category = categoryRepository.findById(dto.getCategory().getId())
                                .orElseThrow(() -> new CategoryNotFoundException());

                // buscamos la brand y la asignamos
                Brand brand = brandRepository.findById(dto.getBrand().getId())
                                .orElseThrow(() -> new BrandNotFoundException());

                Product product = mapper.toEntity(dto);
                product.setCategory(category);
                product.setBrand(brand);

                return mapper.toDto(repository.save(product));
        }

        @Transactional
        @Override
        public ProductDto update(ProductDto dto, Long id) {
                Boolean exists = repository.existsByNameAndIdNot(dto.getName(), dto.getId());

                if (exists) {
                        throw new DuplicateEntityException("Producto", dto.getName());
                }

                Product productDb = repository.findById(id).orElseThrow(() -> new ProductNotFoundException());

                productDb.setName(dto.getName());
                productDb.setDescription(dto.getDescription());
                productDb.setPrice(dto.getPrice());
                productDb.setStock(dto.getStock());
                productDb.setUpdatedAt(LocalDateTime.now());
                // imagen

                // buscamos la category y la asignamos
                Category category = categoryRepository.findById(dto.getCategory().getId())
                                .orElseThrow(() -> new CategoryNotFoundException());
                productDb.setCategory(category);

                // buscamos la brand y la asignamos
                Brand brand = brandRepository.findById(dto.getBrand().getId())
                                .orElseThrow(() -> new BrandNotFoundException());
                productDb.setBrand(brand);

                return mapper.toDto(repository.save(productDb));

        }

        @Override
        public void delete(Long id) {
                super.delete(id, () -> new ProductNotFoundException());
        }

        @Override
        public void activate(Long id) {
                super.activate(id, () -> new ProductNotFoundException());
        }

}
