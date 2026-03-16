package com.billy.techstore.product.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.exception.BrandNotFoundException;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.exception.CategoryNotFoundException;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.cloudinary.CloudinaryService;
import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.entity.ProductImage;
import com.billy.techstore.product.exception.ProductNotFoundException;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.shared.mapper.ProductMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;

@Service
public class ProductServiceImpl extends CommonServiceImpl<ProductDto, Product, ProductRepository, ProductMapper>
                implements ProductService {
        private final CategoryRepository categoryRepository;
        private final BrandRepository brandRepository;
        private final CloudinaryService cloudinaryService;

        public ProductServiceImpl(ProductRepository repository,
                        ProductMapper mapper,
                        CategoryRepository categoryRepository,
                        BrandRepository brandRepository,
                        CloudinaryService cloudinaryService) {

                super(repository, mapper);
                this.categoryRepository = categoryRepository;
                this.brandRepository = brandRepository;
                this.cloudinaryService = cloudinaryService;

        }

        @Override
        public ProductDto findById(Long id) {
                return super.findById(id, () -> new ProductNotFoundException());
        }

        @Transactional
        @Override
        public ProductDto save(ProductDto dto) {
                throwErrorIfEntityExistsByName("Producto", dto.getName(), null);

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
        public ProductDto saveWithImages(ProductDto dto, List<MultipartFile> files) {

                throwErrorIfEntityExistsByName("Producto", dto.getName(), null);

                Category category = categoryRepository.findById(dto.getCategory().getId())
                                .orElseThrow(() -> new CategoryNotFoundException());

                Brand brand = brandRepository.findById(dto.getBrand().getId())
                                .orElseThrow(() -> new BrandNotFoundException());

                Product product = mapper.toEntity(dto);
                product.setCategory(category);
                product.setBrand(brand);

                if (files != null && !files.isEmpty()) {
                        product = repository.save(product);

                        for (MultipartFile file : files) {
                                try {
                                        Map<String, Object> uploadResult = cloudinaryService.uploadFile(file,
                                                        "prod_" + product.getId());

                                        ProductImage img = new ProductImage();
                                        img.setImageUrl(uploadResult.get("secure_url").toString());
                                        img.setPublicId(uploadResult.get("public_id").toString());

                                        product.addImage(img);

                                } catch (IOException e) {
                                        e.printStackTrace();
                                }
                        }
                }

                return mapper.toDto(repository.save(product));
        }

        @Transactional
        @Override
        public ProductDto update(ProductDto dto, Long id) {
                throwErrorIfEntityExistsByName("Producto", dto.getName(), id);

                Product productDb = repository.findById(id).orElseThrow(() -> new ProductNotFoundException());

                productDb.setName(dto.getName());
                productDb.setDescription(dto.getDescription());
                productDb.setPrice(dto.getPrice());
                productDb.setStock(dto.getStock());
                productDb.setUpdatedAt(LocalDateTime.now());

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

        @Transactional
        @Override
        public ProductDto updateWithImages(ProductDto dto, List<MultipartFile> files, Long id) {

                throwErrorIfEntityExistsByName("Producto", dto.getName(), id);

                Product productDb = repository.findById(id).orElseThrow(() -> new ProductNotFoundException());

                productDb.setName(dto.getName());
                productDb.setDescription(dto.getDescription());
                productDb.setPrice(dto.getPrice());
                productDb.setStock(dto.getStock());
                productDb.setUpdatedAt(LocalDateTime.now());

                Category category = categoryRepository.findById(dto.getCategory().getId())
                                .orElseThrow(() -> new CategoryNotFoundException());

                Brand brand = brandRepository.findById(dto.getBrand().getId())
                                .orElseThrow(() -> new BrandNotFoundException());

                productDb.setCategory(category);
                productDb.setBrand(brand);

                if (files != null && !files.isEmpty()) {
                        for (MultipartFile file : files) {
                                try {
                                        Map<String, Object> uploadResult = cloudinaryService.uploadFile(file,
                                                        "prod_" + productDb.getId());

                                        ProductImage img = new ProductImage();
                                        img.setImageUrl(uploadResult.get("secure_url").toString());
                                        img.setPublicId(uploadResult.get("public_id").toString());

                                        productDb.addImage(img);

                                } catch (IOException e) {
                                        e.printStackTrace();
                                }
                        }
                }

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
