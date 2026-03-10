package com.billy.techstore.category.dto;

import java.time.LocalDateTime;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryDto {
    private Long id;

    @NotBlank
    private String name;

    private Boolean active;

    private LocalDateTime createdAt;


}
