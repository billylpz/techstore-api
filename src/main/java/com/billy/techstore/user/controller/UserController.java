package com.billy.techstore.user.controller;

import java.util.Collections;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.billy.techstore.shared.controller.BaseController;
import com.billy.techstore.user.dto.PasswordChangeRequestDto;
import com.billy.techstore.user.dto.UserDto;
import com.billy.techstore.user.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Usuarios", description = "Operaciones relacionadas con la gestión de perfiles de usuario")
public class UserController extends BaseController<UserDto, UserService> {

    public UserController(UserService service) {
        super(service);
    }

    @Override
    @GetMapping("/active")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todos los usuarios (activos)", description = "Obtiene una página de todos las usuarios activos registrados en el sistema. "
            +
            "**Restricciones de acceso:** \n" +
            "* Operación exclusiva para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> getPageActive(Pageable pageable) {
        return super.getPageActive(pageable);
    }

    @Override
    @GetMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @Operation(summary = "Obtener usuario por ID", description = "Busca un usuario en la base de datos. \n\n" +
            "**Restricciones de acceso:** \n" +
            "* El usuario con rol **ADMIN** puede consultar cualquier ID. \n" +
            "* Un usuario con rol **USER** solo puede consultarse a sí mismo (su ID debe coincidir con el token).")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return super.getById(id);
    }

    @GetMapping("/by-term")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Buscar usuarios por término", description = "Permite buscar usuarios por nombre o apellido de forma paginada. \n\n"
            +
            "**Restricciones:** Solo accesible para usuarios con rol **ADMIN**.")
    public ResponseEntity<?> getPageAllByUsernameOrLastname(@PageableDefault(page = 0, size = 10) Pageable pageable,
            @RequestParam String term) {
        return ResponseEntity.ok(service.findByNameOrLastname(term, pageable));
    }

    @Override
    @PutMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @Operation(summary = "Actualizar usuario", description = "Actualiza los datos de un usuario existente. \n\n" +
            "**Restricciones:** \n" +
            "* **ADMIN:** Puede actualizar cualquier usuario. \n" +
            "* **USER:** Solo puede actualizar su propio perfil.")
    public ResponseEntity<?> put(@RequestBody @Valid UserDto dto, BindingResult rs, @PathVariable Long id) {
        return super.put(dto, rs, id);
    }

    @PatchMapping("/change-password")
    @Operation(summary = "Cambiar contraseña", description = "Permite al usuario autenticado cambiar su contraseña actual por una nueva. \n\n"
            +
            "**Nota:** Requiere validación de la contraseña anterior y confirmación.")
    public ResponseEntity<?> changePassword(@RequestBody @Valid PasswordChangeRequestDto request, BindingResult rs) {
        if (rs.hasErrors()) {
            return validate(rs);
        }
        service.changePassword(request);
        return ResponseEntity.ok().body(Collections.singletonMap("message", "Contraseña actualizada correctamente"));
    }

}
