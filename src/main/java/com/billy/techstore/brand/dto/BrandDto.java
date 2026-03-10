package com.billy.techstore.brand.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class BrandDto {
    private Long id;

    @NotBlank
    private String name;

    private Boolean active;
}
