package com.billy.techstore.category.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.exception.CategoryNotFoundException;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.shared.mapper.CategoryMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;

@Service
public class CategoryServiceImpl extends CommonServiceImpl<CategoryDto, Category, CategoryRepository, CategoryMapper>
        implements CategoryService {

    public CategoryServiceImpl(CategoryRepository repository, CategoryMapper mapper) {
        super(repository, mapper);
    }

    @Override
    public CategoryDto findById(Long id) {
        return super.findById(id, () -> new CategoryNotFoundException());
    }

    @Transactional
    @Override
    public CategoryDto save(CategoryDto dto) {
        throwErrorIfEntityExistsByName("Categoria", dto.getName(),null);
        
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    @Override
    public CategoryDto update(CategoryDto dto, Long id) {
        throwErrorIfEntityExistsByName("Categoria", dto.getName(),id);

        Category categoryDb = repository.findById(id).orElseThrow(() -> new CategoryNotFoundException());
        categoryDb.setName(dto.getName());
        return mapper.toDto(repository.save(categoryDb));
    }

    @Override
    public void delete(Long id) {
        super.delete(id, () -> new CategoryNotFoundException());
    }

    @Override
    public void activate(Long id) {
        super.activate(id, () -> new CategoryNotFoundException());
    }

}
