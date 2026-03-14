package com.billy.techstore.shared.interfaces;

import org.springframework.data.domain.Pageable;

import com.billy.techstore.shared.dto.PageResponseDto;

public interface CommonService<E> {
    PageResponseDto<E> findAll(Pageable pageable);

    PageResponseDto<E> findAllActive(Pageable pageable);

    PageResponseDto<E> findByNameContainingIgnoreCase(String name, Pageable pageable);

    E findById(Long id);

    E save(E dto);

    E update(E dto, Long id);

    void delete(Long id);

    void activate(Long id);
}
