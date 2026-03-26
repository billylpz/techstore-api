package com.billy.techstore.product.dto;

import java.util.ArrayList;
import java.util.List;
import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.shared.dto.CommonDto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto extends CommonDto {

    @NotBlank
    private String description;

    @Min(1)
    private Double price;

    @Min(1)
    private Integer stock;

    @NotNull
    private CategoryDto category;

    @NotNull
    private BrandDto brand;

    private List<ProductImageDto> images;

    public ProductDto() {
        this.images = new ArrayList<>();
    }
}
