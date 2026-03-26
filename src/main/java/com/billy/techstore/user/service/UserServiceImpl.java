package com.billy.techstore.user.service;

import java.util.function.Supplier;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.billy.techstore.security.dto.RegisterRequest;
import com.billy.techstore.shared.exception.DuplicateEntityException;
import com.billy.techstore.shared.mapper.UserMapper;
import com.billy.techstore.shared.service.CommonServiceImpl;
import com.billy.techstore.user.dto.UserDto;
import com.billy.techstore.user.entity.Role;
import com.billy.techstore.user.entity.User;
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

    @Transactional
    @Override
    public UserDto save(UserDto dto) {
        checkUsernameOrEmailDuplicate(dto.getUsername(), dto.getEmail(), null);
        User user = mapper.toEntity(dto);

        // Contraseña temporal (debe cambiarse luego)
        user.setPassword(passwordEncoder.encode("tienda2026"));

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        user.addRole(adminRole);
        user.setActive(true);

        return mapper.toDto(repository.save(user));
    }

    @Override
    public UserDto update(UserDto dto, Long id) {
        checkUsernameOrEmailDuplicate(dto.getUsername(), dto.getEmail(), id);

        User userDb = repository.findById(id)
                .orElseThrow(() -> new UserNotFoundException());
        userDb.setName(dto.getName());
        userDb.setLastname(dto.getLastname());
        userDb.setEmail(dto.getEmail());
        userDb.setUsername(dto.getUsername());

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

    /*------------ Helpers*/

    @Override
    protected Supplier<RuntimeException> entityNotFoundSupplier() {
        return () -> new UserNotFoundException();
    }

    private void checkUsernameOrEmailDuplicate(String username, String email, Long id) {
        if (id != null) {// for updates
            if (repository.existsByUsernameAndIdNot(username, id)) {
                throw new DuplicateEntityException("User", "username", username);
            } else if (repository.existsByEmailAndIdNot(email, id)) {
                throw new DuplicateEntityException("User", "email", email);
            }
        } else {// for new entities
            if (repository.existsByUsername(username)) {
                throw new DuplicateEntityException("User", "username", username);
            } else if (repository.existsByEmail(email)) {
                throw new DuplicateEntityException("User", "email", email);
            }
        }
    }

}
