package com.billy.techstore.shared.mapper;

import org.mapstruct.Mapper;

import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.entity.Brand;



@Mapper(componentModel = "spring")
public interface BrandMapper extends BaseMapper<Brand,BrandDto>{

}
