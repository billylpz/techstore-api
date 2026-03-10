package com.billy.techstore.category.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.category.service.CategoryService;
import com.billy.techstore.shared.controller.BaseController;

@RestController
@RequestMapping("/api/categories")
public class CategoryController extends BaseController<CategoryDto, CategoryService> {
    public CategoryController(CategoryService service) {
        super(service);
    }

}
