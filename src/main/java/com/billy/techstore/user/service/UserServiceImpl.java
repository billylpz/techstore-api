package com.billy.techstore.user.service;

import java.util.function.Supplier;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.shared.dto.PageResponseDto;
import com.billy.techstore.shared.exception.DuplicateEntityException;
import com.billy.techstore.shared.mapper.UserMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;
import com.billy.techstore.user.dto.PasswordChangeRequestDto;
import com.billy.techstore.user.dto.UserDto;
import com.billy.techstore.user.entity.Role;
import com.billy.techstore.user.entity.User;
import com.billy.techstore.user.exception.InvalidPasswordException;
import com.billy.techstore.user.exception.UserNotFoundException;
import com.billy.techstore.user.repository.RoleRepository;
import com.billy.techstore.user.repository.UserRepository;

@Service
public class UserServiceImpl extends CommonServiceImpl<UserDto, User, UserRepository, UserMapper>
        implements UserService {
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository repository, UserMapper mapper, RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {
        super(repository, mapper);
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    @Override
    public PageResponseDto<UserDto> findByNameOrLastname(String term, Pageable pageable) {
        Page<UserDto> page = repository.findByNameOrLastname(term, pageable)
                .map(user -> mapper.toDto(user));
        return new PageResponseDto<UserDto>(page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast());
    }

    @Transactional
    @Override
    public UserDto save(UserDto dto) {
        checkUsernameOrEmailDuplicate(dto.getUsername(), dto.getEmail(), null);
        User user = mapper.toEntity(dto);
        user.setName(user.getName().trim());
        user.setLastname(user.getLastname().trim());
        user.setEmail(user.getEmail().trim());
        user.setUsername(user.getUsername().trim());

        // Contraseña temporal (debe cambiarse luego)
        user.setPassword(passwordEncoder.encode("tienda2026"));

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        user.addRole(userRole);
        user.addRole(adminRole);
        user.setActive(true);

        return mapper.toDto(repository.save(user));
    }

    @Override
    @Transactional
    public UserDto update(UserDto dto, Long id) {
        checkUsernameOrEmailDuplicate(dto.getUsername(), dto.getEmail(), id);

        User userDb = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException());
        userDb.setName(dto.getName().trim());
        userDb.setLastname(dto.getLastname().trim());
        userDb.setEmail(dto.getEmail().trim());
        userDb.setUsername(dto.getUsername().trim());

        return mapper.toDto(repository.save(userDb));
    }

    @Transactional
    @Override
    public UserDto register(RegisterRequest request) {
        checkUsernameOrEmailDuplicate(request.getUsername(), request.getEmail(), null);

        User user = new User();
        user.setName(request.getName());
        user.setLastname(request.getLastname());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        user.addRole(userRole);

        return mapper.toDto(repository.save(user));
    }

    @Override
    @Transactional
    public void changePassword(PasswordChangeRequestDto request) {
        User userDetails = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if (userDetails.getId() == null) {
            throw new RuntimeException("No se pudo identificar al usuario autenticado");
        }

        User userDb = repository.findById(userDetails.getId())
                .orElseThrow(() -> new UserNotFoundException());


        if (!passwordEncoder.matches(request.getCurrentPassword().trim(), userDb.getPassword())) {
            throw new InvalidPasswordException("La contraseña actual no coincide!");
        }

        // Opcional
        // if (passwordEncoder.matches(request.getNewPassword(), userDb.getPassword()))
        // {
        // throw new RuntimeException("La nueva contraseña no puede ser igual a la
        // actual");

        // }

        userDb.setPassword(passwordEncoder.encode(request.getNewPassword().trim()));
        repository.save(userDb);
    }

    /*------------ Helpers*/

    @Override
    protected Supplier<RuntimeException> entityNotFoundSupplier() {
        return () -> new UserNotFoundException();
    }

    private void checkUsernameOrEmailDuplicate(String username, String email, Long id) {
        if (id != null) {// for updates
            if (repository.existsByUsernameAndIdNot(username.trim(), id)) {
                throw new DuplicateEntityException("User", "username", username);
            } else if (repository.existsByEmailAndIdNot(email.trim(), id)) {
                throw new DuplicateEntityException("User", "email", email);
            }
        } else {// for new entities
            if (repository.existsByUsername(username.trim())) {
                throw new DuplicateEntityException("User", "username", username);
            } else if (repository.existsByEmail(email.trim())) {
                throw new DuplicateEntityException("User", "email", email);
            }
        }
    }

}
