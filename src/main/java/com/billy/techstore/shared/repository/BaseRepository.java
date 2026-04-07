package com.billy.techstore.shared.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;


@NoRepositoryBean
public interface BaseRepository<E> extends JpaRepository<E, Long> {
    Boolean existsByNameAndIdNot(String name, Long id);

    Boolean existsByName(String name);

    Page<E> findAllByActiveTrue(Pageable pageable);
    
    @Query("SELECT e from #{#entityName} e WHERE (:name IS NULL OR LOWER(e.name) LIKE(CONCAT('%',LOWER(:name),'%'))) "+
        "AND (:active IS NULL OR e.active = :active)")
    Page<E> findByFilters(String name, Boolean active, Pageable pageable);
}
