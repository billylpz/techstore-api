package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.category.entity.Category;


@Mapper(componentModel = "spring")
public interface CategoryMapper extends BaseMapper<Category,CategoryDto>{


}
