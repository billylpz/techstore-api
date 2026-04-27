package com.billy.techstore.brand.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.service.BrandService;
import com.billy.techstore.shared.controller.BaseController;

import io.swagger.v3.oas.annotations.tags.Tag;


@RestController
@RequestMapping("/api/brands")
@Tag(name = "Marcas", description = "Operaciones relacionadas con la gestión de marcas.")
public class BrandController extends BaseController<BrandDto,BrandService> {

    public BrandController(BrandService service) {
        super(service);
    }

}
