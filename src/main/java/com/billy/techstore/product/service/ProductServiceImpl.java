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
import com.billy.techstore.cloudinary.service.CloudinaryService;
import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.entity.ProductImage;
import com.billy.techstore.product.exception.ProductImageNotFoundException;
import com.billy.techstore.product.exception.ProductNotFoundException;
import com.billy.techstore.product.repository.ProductImageRepository;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.shared.mapper.ProductMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;

@Service
public class ProductServiceImpl extends CommonServiceImpl<ProductDto, Product, ProductRepository, ProductMapper>
                implements ProductService {
        private final CategoryRepository categoryRepository;
        private final BrandRepository brandRepository;
        private final CloudinaryService cloudinaryService;
        private final ProductImageRepository productImageRepository;

        public ProductServiceImpl(ProductRepository repository,
                        ProductMapper mapper,
                        CategoryRepository categoryRepository,
                        BrandRepository brandRepository,
                        CloudinaryService cloudinaryService,
                        ProductImageRepository productImageRepository) {

                super(repository, mapper);
                this.categoryRepository = categoryRepository;
                this.brandRepository = brandRepository;
                this.cloudinaryService = cloudinaryService;
                this.productImageRepository = productImageRepository;

        }

        @Override
        public ProductDto findById(Long id) {
                return super.findById(id, () -> new ProductNotFoundException());
        }

        @Transactional
        @Override
        public ProductDto save(ProductDto dto) {
                return mapper.toDto(productBuilderToSave(dto, null));
        }

        @Transactional
        @Override
        public ProductDto saveWithImages(ProductDto dto, List<MultipartFile> files) {
                return mapper.toDto(productBuilderToSave(dto, files));
        }

        @Transactional
        @Override
        public ProductDto update(ProductDto dto, Long id) {
                return mapper.toDto(productBuilderToUpdate(dto, id, null));
        }

        @Transactional
        @Override
        public ProductDto updateWithImages(ProductDto dto, List<MultipartFile> files, Long id) {
                return mapper.toDto(productBuilderToUpdate(dto, id, files));
        }

        @Override
        public void delete(Long id) {
                super.delete(id, () -> new ProductNotFoundException());
        }

        @Override
        public void activate(Long id) {
                super.activate(id, () -> new ProductNotFoundException());
        }

        // ---------------Helpers
        Category resolveCategory(Long idCategory) {
                return categoryRepository.findById(idCategory)
                                .orElseThrow(() -> new CategoryNotFoundException());
        }

        Brand resolveBrand(Long idCategory) {
                return brandRepository.findById(idCategory)
                                .orElseThrow(() -> new BrandNotFoundException());
        }

        // Recibe un Producto y le asigna las fotos, si no hay fotos no se ejecuta este
        // codigo.
        void uploadPhotos(Product product, List<MultipartFile> files) {
                if (files != null && !files.isEmpty()) {
                        if (product.getId() == null) {
                                product = repository.save(product);
                        }

                        for (MultipartFile file : files) {
                                try {
                                        Map<String, Object> uploadResult = cloudinaryService.uploadFile(file,
                                                        "prod_" + product.getId());

                                        ProductImage img = new ProductImage();
                                        img.setImageUrl(uploadResult.get("secure_url").toString());
                                        img.setPublicId(uploadResult.get("public_id").toString());

                                        product.addImage(img);
                                } catch (IOException e) {
                                        throw new RuntimeException("Error subiendo imagen", e);
                                }
                        }
                }
        };

        // Recibe un producto nuevo, asigna sus propiedades y lo devuelve persistido.
        private Product productBuilderToSave(ProductDto dto, List<MultipartFile> files) {
                throwErrorIfEntityExistsByName("Producto", dto.getName(), null);

                Product product = mapper.toEntity(dto);
                product.setCategory(resolveCategory(dto.getCategory().getId()));
                product.setBrand(resolveBrand(dto.getBrand().getId()));
                uploadPhotos(product, files);

                return repository.save(product);
        }

        // Recibe un producto existente, actualiza sus propiedades y lo devuelve.
        private Product productBuilderToUpdate(ProductDto dto, Long id, List<MultipartFile> files) {
                throwErrorIfEntityExistsByName("Producto", dto.getName(), id);

                Product productDb = repository.findById(id).orElseThrow(() -> new ProductNotFoundException());
                productDb.setName(dto.getName());
                productDb.setDescription(dto.getDescription());
                productDb.setPrice(dto.getPrice());
                productDb.setStock(dto.getStock());
                productDb.setUpdatedAt(LocalDateTime.now());
                productDb.setCategory(resolveCategory(dto.getCategory().getId()));
                productDb.setBrand(resolveBrand(dto.getBrand().getId()));
                uploadPhotos(productDb, files);

                return repository.save(productDb);
        }

        @Transactional
        @Override
        public void deleteProductImage(String publicId) {
                if (productImageRepository.existsByPublicId(publicId)) {
                        try {
                                cloudinaryService.deleteImage(publicId);
                                productImageRepository.deleteByPublicId(publicId);
                        } catch (IOException e) {
                                throw new RuntimeException("Error al eliminar imagen", e);
                        }
                } else {
                        throw new ProductImageNotFoundException();
                }
        }

}
