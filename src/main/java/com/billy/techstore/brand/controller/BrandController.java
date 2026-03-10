package com.billy.techstore.brand.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.service.BrandService;
import com.billy.techstore.shared.controller.BaseController;


@RestController
@RequestMapping("/api/brands")
public class BrandController extends BaseController<BrandDto,BrandService> {

    public BrandController(BrandService service) {
        super(service);
    }

}
