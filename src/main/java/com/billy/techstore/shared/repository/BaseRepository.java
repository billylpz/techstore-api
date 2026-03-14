package com.billy.techstore.shared.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;


@NoRepositoryBean
public interface BaseRepository<E> extends JpaRepository<E, Long> {
    Page<E> findByActiveTrue(Pageable pageable);

    Page<E> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Boolean existsByNameAndIdNot(String name, Long id);

    Boolean existsByName(String name);
}
