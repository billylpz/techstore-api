package com.billy.techstore.product.controller;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.billy.techstore.product.dto.ProductDto;
import com.billy.techstore.product.service.ProductService;
import com.billy.techstore.shared.controller.BaseController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Productos", description = "Operaciones relacionadas con la gestión de productos.")
public class ProductController extends BaseController<ProductDto, ProductService> {

    public ProductController(ProductService service) {
        super(service);
    }

    @GetMapping("/by-filter-active")
    @PreAuthorize("permitAll()")
    @Operation(summary = "Listar todas las entidades por filtro (activos)", description = "Obtiene una página de todas las entidades activas registradas en el sistema, "
            +
            "filtrados por estado de nombre, categoria o marca. \n\n" +
            "**Restricciones:** \n" +
            "* Ninguna")
    public ResponseEntity<?> getPageAllByFilterOnlyActive(@PageableDefault(page = 0, size = 10) Pageable pageable,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String categoryId,
            @RequestParam(required = false) String brandId) {

        return ResponseEntity.ok(service.findAllByFilterOnlyActive(name, categoryId, brandId, pageable));
    }

    @Override
    @GetMapping("/{id:[0-9]+}")
    @PreAuthorize("permitAll()")
    @Operation(summary = "Obtiene una entidad por su id", description = "**Restricciones:** \n\n" +
            "* Ninguna.")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return super.getById(id);
    }

    @PostMapping("/with-images")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Persistir un producto con sus respectivas imágenes.", description = "Permite guardar un producto con sus respectivas imágenes.\n\n"
            +
            "**Restricciones:** \n\n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> postWithImages(@ModelAttribute @Valid ProductDto dto, BindingResult rs,
            @RequestParam(required = false) List<MultipartFile> files) {
        if (rs.hasErrors()) {
            return validate(rs);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveWithImages(dto, files));
    }

    @PutMapping("/with-images/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualiza un producto con sus respectivas imágenes.", description = "Permite actualizar un producto con sus respectivas imágenes.\n\n"
            +
            "**Restricciones:** \n\n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> putWithImages(@ModelAttribute @Valid ProductDto dto, BindingResult rs,
            @RequestParam(required = false) List<MultipartFile> files, @PathVariable Long id) {
        if (rs.hasErrors()) {
            return validate(rs);
        }

        return ResponseEntity.status(HttpStatus.OK).body(service.updateWithImages(dto, files, id));
    }

    @DeleteMapping("/product-image")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar imagen de un producto.", description = "Elimina la imagen de un producto.\n\n"
            +
            "**Restricciones:** \n\n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> deleteProductImage(@RequestParam String publicId) {
        service.deleteProductImage(publicId);
        return ResponseEntity.noContent().build();
    }

}
