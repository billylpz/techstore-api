package com.billy.techstore.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.category.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryDto toDto(Category category);

    Category toEntity(CategoryDto categoryDto);

}
