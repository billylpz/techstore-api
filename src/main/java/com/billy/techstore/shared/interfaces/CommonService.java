package com.billy.techstore.shared.interfaces;

import org.springframework.data.domain.Pageable;

import com.billy.techstore.shared.dto.PageResponse;

public interface CommonService<E> {
    PageResponse<E> findAll(Pageable pageable);

    PageResponse<E> findAllActive(Pageable pageable);

    E findById(Long id);

    E save(E dto);

    E update(E dto, Long id);

    void delete(Long id);

    void activate(Long id);
}
