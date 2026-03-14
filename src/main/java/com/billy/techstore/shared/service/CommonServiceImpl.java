package com.billy.techstore.shared.service;

import java.util.function.Supplier;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.entity.BaseEntity;
import com.billy.techstore.shared.interfaces.CommonService;
import com.billy.techstore.shared.mapper.BaseMapper;
import com.billy.techstore.shared.repository.BaseRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class CommonServiceImpl<D, E extends BaseEntity, R extends BaseRepository<E>, M extends BaseMapper<E, D>>
        implements CommonService<D> {
    protected final R repository;
    protected final M mapper;

    @Transactional(readOnly = true)
    @Override
    public PageResponseDto<D> findAll(Pageable pageable) {
        Page<D> page = repository.findAll(pageable)
                .map(entity -> mapper.toDto(entity));

        return new PageResponseDto<D>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Transactional(readOnly = true)
    @Override
    public PageResponseDto<D> findAllActive(Pageable pageable) {
        Page<D> page = repository.findByActiveTrue(pageable)
                .map(entity -> mapper.toDto(entity));

        return new PageResponseDto<>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Transactional(readOnly = true)
    @Override
    public PageResponseDto<D> findByNameContainingIgnoreCase(String name, Pageable pageable) {
        Page<D> page = repository.findByNameContainingIgnoreCase(name, pageable)
                .map(entity -> mapper.toDto(entity));
        return new PageResponseDto<D>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Transactional(readOnly = true)
    protected D findById(Long id, Supplier<RuntimeException> exceptionSupplier) {
        return repository.findById(id)
                .map(entity -> mapper.toDto(entity))
                .orElseThrow(exceptionSupplier);
    }

    @Transactional
    protected void delete(Long id, Supplier<RuntimeException> exceptionSupplier) {
        E entity = repository.findById(id).orElseThrow(exceptionSupplier);
        entity.setActive(false);
        this.repository.save(entity);
    }

    @Transactional
    protected void activate(Long id, Supplier<RuntimeException> exceptionSupplier) {
        E entity = repository.findById(id).orElseThrow(exceptionSupplier);
        entity.setActive(true);
        repository.save(entity);
    }

}
