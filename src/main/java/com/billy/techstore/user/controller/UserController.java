package com.billy.techstore.user.controller;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.billy.techstore.shared.controller.BaseController;
import com.billy.techstore.user.dto.UserDto;
import com.billy.techstore.user.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController extends BaseController<UserDto, UserService> {

    public UserController(UserService service) {
        super(service);
    }

    @Override
    @GetMapping("/active")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getPageActive(@PageableDefault(page = 0, size = 10) Pageable pageable) {
        return super.getPageActive(pageable);
    }

    @Override
    @GetMapping("/by-name")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getPageAllByName(@PageableDefault(page = 0, size = 10) Pageable pageable,
            @RequestParam String name) {
        return ResponseEntity.ok(service.findByNameContainingIgnoreCase(name, pageable));
    }

    @Override
    @GetMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return super.getById(id);
    }

    @GetMapping("/by-term")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getPageAllByUsernameOrLastname(@PageableDefault(page = 0, size = 10) Pageable pageable,
            @RequestParam String term) {
        return ResponseEntity.ok(service.findByNameOrLastname(term, pageable));
    }

    @Override
    @PutMapping("/{id:[0-9]+}")
    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public ResponseEntity<?> put(@RequestBody @Valid UserDto dto, BindingResult rs, @PathVariable Long id) {
        return super.put(dto, rs, id);
    }

}
