package com.billy.techstore.shared.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public abstract class CommonDto {
    private Long id;

    @NotBlank
    private String name;

    private Boolean active;

    private LocalDateTime createdAt;
}
