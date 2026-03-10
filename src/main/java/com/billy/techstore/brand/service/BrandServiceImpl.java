package com.billy.techstore.brand.service;

import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.billy.techstore.brand.dto.BrandDto;
import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.exception.BrandNotFoundException;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.mapper.BrandMapper;
import com.billy.techstore.shared.dto.PageResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {
    private final BrandRepository repository;
    private final BrandMapper mapper;

    @Override
    public PageResponse<BrandDto> findAll(Pageable pageable) {

        Page<BrandDto> page = this.repository.findAll(pageable)
                .map(brand -> mapper.toDto(brand));

        return new PageResponse<BrandDto>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Override
    public PageResponse<BrandDto> findAllActive(Pageable pageable) {
        Page<BrandDto> page = this.repository.findByActiveTrue(pageable)
                .map(brand -> mapper.toDto(brand));

        return new PageResponse<BrandDto>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());

    }

    @Override
    public BrandDto findById(Long id) {
        return this.repository.findById(id)
                .map(brand -> this.mapper.toDto(brand))
                .orElseThrow(() -> new BrandNotFoundException());
    }

    @Override
    public BrandDto save(BrandDto dto) {
        return this.mapper.toDto(this.repository.save(this.mapper.toEntity(dto)));
    }

    @Override
    public BrandDto update(BrandDto dto, Long id) {
        Brand brandDb = this.repository.findById(id).orElseThrow(() -> new BrandNotFoundException());
        brandDb.setName(dto.getName());
        brandDb.setUpdatedAt(LocalDateTime.now());
        return this.mapper.toDto(this.repository.save(brandDb));

    }

    @Override
    public void delete(Long id) {
        Brand brandDb = this.repository.findById(id).orElseThrow(() -> new BrandNotFoundException());
        brandDb.setActive(false);
        brandDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(brandDb);
    }

     @Override
    public void activate(Long id) {
         Brand brandDb = this.repository.findById(id).orElseThrow(() -> new BrandNotFoundException());
        brandDb.setActive(true);
        brandDb.setUpdatedAt(LocalDateTime.now());
        this.repository.save(brandDb);
    }

}
