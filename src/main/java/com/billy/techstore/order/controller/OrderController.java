package com.billy.techstore.order.controller;

import java.util.HashMap;
import java.util.Map;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.billy.techstore.order.dto.OrderDto;
import com.billy.techstore.order.service.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequestMapping("/api/orders")
@RestController
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Operaciones relacionadas con la gestión de ordenes.")
public class OrderController {
    private final OrderService service;

    @GetMapping("/history")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Listar todas las órdenes del usuario", description = "Obtiene una página de todas las órdenes creadas por el usuario.\n\n"
            +
            "**Restricciones:** \n" +
            "* Un usuario **Autenticado** sólo puede consultar órdenes de sí mismo (su ID del token).")
    public ResponseEntity<?> getPageAllMyOrders(@PageableDefault(page = 0, size = 5) Pageable pageable) {
        return ResponseEntity.ok(service.findAllPageByUserId(pageable));
    }

    @GetMapping("/history/pdf/{orderId}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Obtener pdf de la orden del usuario", description = "Permite ver en pdf la orden del usuario.\n\n"
            +
            "**Restricciones:** \n" +
            "* El usuario **Autenticado** sólo puede ver la pdf de las órdenes creadas por él.")
    public ResponseEntity<byte[]> exportOrderPdf(@PathVariable Long orderId) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=pedido_" + orderId + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(service.generateOrderPdf(orderId));
    }

    @GetMapping("/{id:[0-9]+}")
    @Operation(summary = "Obtener la orden por ID", description = "Busca una orden en la base de datos. \n\n" +
            "**Restricciones de acceso:** \n" +
            "* Un usuario **Autenticado** sólo puede consultar órdenes de sí mismo (su ID del token).")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Persistencia de una orden.", description = "Permite guardar una orden en la base de datos.\n\n"
            +
            "**Restricciones:** \n\n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**,**USER**.")
    public ResponseEntity<?> post(@RequestBody @Valid OrderDto dto, BindingResult rs) {
        if (rs.hasErrors()) {
            return validate(rs);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    // validation method
    private ResponseEntity<?> validate(BindingResult rs) {
        Map<String, String> errors = new HashMap<>();
        rs.getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
