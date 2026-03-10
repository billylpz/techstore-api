package com.billy.techstore.shared.controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.billy.techstore.shared.interfaces.CommonService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class BaseController<E, S extends CommonService<E>> {
    protected final S service;

    @GetMapping("/page-all")
    public ResponseEntity<?> getPageAll(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(this.service.findAll(pageable));
    }

    @GetMapping("/page-active")
    public ResponseEntity<?> getPageActive(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(this.service.findAllActive(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(this.service.findById(id));

    }

    @PostMapping
    public ResponseEntity<?> post(@RequestBody @Valid E dto, BindingResult rs) {
        if (rs.hasErrors()) {
            return this.validate(rs);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(this.service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> put(@RequestBody @Valid E dto, BindingResult rs, @PathVariable Long id) {
        if (rs.hasErrors()) {
            return this.validate(rs);
        }
        return ResponseEntity.status(HttpStatus.OK).body(this.service.update(dto, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        this.service.delete(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<?> activateProduct(@PathVariable Long id) {
        this.service.activate(id);
        return ResponseEntity.ok(Collections.singletonMap("message","Recurso activado!"));
    }

    // validation method
    protected ResponseEntity<?> validate(BindingResult rs) {
        Map<String, String> errors = new HashMap<>();
        rs.getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
