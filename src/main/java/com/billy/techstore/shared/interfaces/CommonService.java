package com.billy.techstore.shared.interfaces;

import org.springframework.data.domain.Pageable;

import com.billy.techstore.shared.dto.PageResponseDto;

public interface CommonService<D> {
    PageResponseDto<D> findAll(Pageable pageable);

    PageResponseDto<D> findAllByActiveTrue(Pageable pageable);

    PageResponseDto<D> findByFilters(String name, String activeSelection, Pageable pageable) ;

    D findById(Long id);

    D save(D dto);

    D update(D dto, Long id);

    void delete(Long id);

    void activate(Long id);
}
