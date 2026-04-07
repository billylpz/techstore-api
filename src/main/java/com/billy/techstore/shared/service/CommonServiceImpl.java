package com.billy.techstore.shared.service;

import java.util.function.Supplier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.entity.BaseEntity;
import com.billy.techstore.shared.exception.DuplicateEntityException;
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

        @Override
        @Transactional(readOnly = true)
        public PageResponseDto<D> findAllByActiveTrue(Pageable pageable) {
                Page<D> page = repository.findAllByActiveTrue(pageable)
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
        public PageResponseDto<D> findByFilters(String name, String activeSelection, Pageable pageable) {
                Boolean active = null;

                if (activeSelection != null) {
                        activeSelection = activeSelection.trim();
                        if (activeSelection.isBlank() || activeSelection.equals("1"))// active/inactive
                                active = null;
                        else if (activeSelection.equals("2"))// only active
                                active = true;
                        else if (activeSelection.equals("3"))// only inactive
                                active = false;

                }

                name = (name != null && !name.isBlank() ? name.trim() : null);

                Page<D> page = repository.findByFilters(name, active, pageable)
                                .map(entity -> mapper.toDto(entity));
                return new PageResponseDto<D>(page.getContent(),
                                page.getNumber(),
                                page.getSize(),
                                page.getTotalElements(),
                                page.getTotalPages(),
                                page.isFirst(),
                                page.isLast());
        }

        @Override
        @Transactional(readOnly = true)
        public D findById(Long id) {
                return repository.findById(id)
                                .map(entity -> mapper.toDto(entity))
                                .orElseThrow(entityNotFoundSupplier());
        }

        @Override
        @Transactional
        public void delete(Long id) {
                E entity = repository.findById(id).orElseThrow(entityNotFoundSupplier());
                entity.setActive(false);
                this.repository.save(entity);
        }

        @Override
        @Transactional
        public void activate(Long id) {
                E entity = repository.findById(id).orElseThrow(entityNotFoundSupplier());
                entity.setActive(true);
                repository.save(entity);
        }

        // --------------------------------HELPERS
        protected void throwErrorIfEntityExistsByName(String entityName, String dtoName, Long entityId) {
                Boolean exists = false;

                // This is for updates:
                // In case you only want to change other properties but keep the same name.
                // If another entity with the same name but with another id exists, returns
                // true.
                if (entityId != null) {
                        exists = repository.existsByNameAndIdNot(dtoName, entityId);

                } else { // This is for persistence, you dont need to pass the id here because a new
                         // entity doesn't have an id.
                        exists = repository.existsByName(dtoName);
                }

                if (exists) {
                        throw new DuplicateEntityException(entityName, "nombre", dtoName);
                }
        }

        protected abstract Supplier<RuntimeException> entityNotFoundSupplier();

}
