package com.billy.techstore.category.service;

import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.billy.techstore.category.dto.CategoryDto;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.exception.CategoryNotFoundException;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.mapper.CategoryMapper;
import com.billy.techstore.shared.dto.PageResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    public PageResponse<CategoryDto> findAll(Pageable pageable) {
        Page<CategoryDto> page = this.repository.findAll(pageable)
                .map(category -> this.mapper.toDto(category));

        return new PageResponse<CategoryDto>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    public PageResponse<CategoryDto> findAllActive(Pageable pageable) {
        Page<CategoryDto> page = this.repository.findByActiveTrue(pageable)
                .map(category -> this.mapper.toDto(category));

        return new PageResponse<CategoryDto>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    public CategoryDto findById(Long id) {
        return this.repository.findById(id)
                .map(category -> this.mapper.toDto(category))
                .orElseThrow(() -> new CategoryNotFoundException());
    }

    @Override
    public CategoryDto save(CategoryDto dto) {
        return this.mapper.toDto(this.repository.save(this.mapper.toEntity(dto)));
    }

    @Override
    public CategoryDto update(CategoryDto dto, Long id) {
        Category categoryDb = this.repository.findById(id).orElseThrow(() -> new CategoryNotFoundException());
        categoryDb.setName(dto.getName());
        categoryDb.setUpdatedAt(LocalDateTime.now());
        return this.mapper.toDto(this.repository.save(categoryDb));
    }

    @Override
    public void delete(Long id) {
        Category categoryDb = this.repository.findById(id).orElseThrow(() -> new CategoryNotFoundException());
        categoryDb.setActive(false);
        categoryDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(categoryDb);
    }

     @Override
    public void activate(Long id) {
        Category categoryDb = this.repository.findById(id).orElseThrow(() -> new CategoryNotFoundException());
        categoryDb.setActive(true);
        categoryDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(categoryDb);
    }

}
