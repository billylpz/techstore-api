package com.billy.techstore.shared.controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.billy.techstore.shared.interfaces.CommonService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class BaseController<D, S extends CommonService<D>> {
    protected final S service;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todas las entidades (incluye inactivos)", description = "Obtiene una página de todas las entidades registradas en el sistema, "
            +
            "sin filtrar por estado de activación. \n\n" +
            "**Restricciones:** \n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> getPageAll(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(service.findAll(pageable));
    }

    @GetMapping("/active")
    @PreAuthorize("permitAll()")
    @Operation(summary = "Listar todas las entidades (activas)", description = "Obtiene una página de todas las entidades registradas en el sistema.\n\n "
            +
            "**Restricciones:** \n" +
            "* Ninguna")
    public ResponseEntity<?> getPageActive(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return ResponseEntity.ok(service.findAllByActiveTrue(pageable));
    }

    @GetMapping("/by-filters")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todas las entidades por filtro", description = "Obtiene una página de todas las entidades registradas en el sistema, "
            +
            "filtradas por nombre o estado de activación. \n\n" +
            "**Restricciones:** \n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> getPageByFilters(@PageableDefault(page = 0, size = 10) Pageable pageable,
            @RequestParam(required = false) String name, @RequestParam(required = false) String activeSelection) {
        return ResponseEntity.ok(service.findByFilters(name, activeSelection, pageable));
    }

    @GetMapping("/{id:[0-9]+}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @Operation(summary = "Obtiene una entidad por su id", description = "**Restricciones:** \n\n" +
            "* Operación exclusiva para usuarios con role **ADMIN** y **USER**.")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));

    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Persistencia de entidad", description = "Permite persistir una entidad en la base de datos.\n\n" +
            "**Restricciones:** \n" +
            "* Operación exclusiva para usuarios con role **ADMIN**.")
    public ResponseEntity<?> post(@RequestBody @Valid D dto, BindingResult rs) {
        if (rs.hasErrors()) {
            return validate(rs);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualización de entidad", description = "Permite actualizar una entidad en la base de datos.\n\n"
            +
            "**Restricciones de acceso:** \n" +
            "* Operación exclusiva para usuarios con role **ADMIN**.")
    public ResponseEntity<?> put(@RequestBody @Valid D dto, BindingResult rs, @PathVariable Long id) {
        if (rs.hasErrors()) {
            return validate(rs);
        }
        return ResponseEntity.status(HttpStatus.OK).body(service.update(dto, id));
    }

    @DeleteMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminación de entidad", description = "Permite desactivar una entidad en la base de datos.\n\n" +
            "**Restricciones:** \n" +
            "* Operación exclusiva para usuarios con role **ADMIN**.")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id:[0-9]+}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Activación de entidad", description = "Permite activar una entidad en la base de datos.\n\n" +
            "**Restricciones:** \n" +
            "* Operación exclusiva para usuarios con role **ADMIN**.")
    public ResponseEntity<?> activate(@PathVariable Long id) {
        service.activate(id);
        return ResponseEntity.ok(Collections.singletonMap("message", "Recurso activado!"));
    }

    // validation method
    protected ResponseEntity<?> validate(BindingResult rs) {
        Map<String, String> errors = new HashMap<>();
        rs.getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

}
