package com.billy.techstore.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.entity.Brand;



@Mapper(componentModel = "spring")
public interface BrandMapper {

    BrandDto toDto(Brand brand);

    Brand toEntity(BrandDto brandDto);

}
