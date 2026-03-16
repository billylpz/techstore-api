package com.billy.techstore.product.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.category.dto.CategoryDto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductDto {
    private Long id;

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @Min(1)
    private Double price;

    @Min(1)
    private Integer stock;

    private Boolean active;

    private LocalDateTime createdAt;

    @NotNull
    private CategoryDto category;

    @NotNull
    private BrandDto brand;

    private List<ProductImageDto> images;

    public ProductDto() {
        this.images = new ArrayList<>();
    }
}
