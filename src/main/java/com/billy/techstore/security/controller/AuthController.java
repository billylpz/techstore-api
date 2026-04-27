package com.billy.techstore.security.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.billy.techstore.security.dto.LoginRequest;
import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.security.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Operaciones relacionadas con la autenticación del usuario.")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final AuthService service;

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", 
    description = "Autentica al usuario con sus credenciales y devuelve un Token JWT válido para acceder a los recursos protegidos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Autenticación exitosa, devuelve el token"),
            @ApiResponse(responseCode = "401", description = "Credenciales incorrectas (usuario o contraseña inválidos)"),
            @ApiResponse(responseCode = "400", description = "Datos de entrada con formato incorrecto")
    })
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest request, BindingResult rs) {

        if (rs.hasErrors()) {
            return validate(rs);
        }

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(auth);

        return ResponseEntity.ok(service.getToken(request.getUsername()));
    }

    @PostMapping("/register")
    @Operation(summary = "Registrar nuevo usuario", 
    description = "Crea una nueva cuenta de usuario en el sistema. Por defecto, se le asigna el rol de usuario.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario registrado exitosamente"),
            @ApiResponse(responseCode = "400", description = "Error de validación o el nombre de usuario ya existe")
    })
    public ResponseEntity<?> register(@RequestBody @Valid RegisterRequest request, BindingResult rs) {
        if (rs.hasErrors()) {
            return validate(rs);
        }
        return ResponseEntity.ok(service.register(request));
    }

    // validation method
    private ResponseEntity<?> validate(BindingResult rs) {
        Map<String, String> errors = new HashMap<>();
        rs.getFieldErrors().forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
