package com.billy.techstore.user.service;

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

    public UserServiceImpl(UserRepository repository, UserMapper mapper, RoleRepository roleRepository,PasswordEncoder passwordEncoder) {
        super(repository, mapper);
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDto findById(Long id) {
        return super.findById(id, () -> new UserNotFoundException());
    }

    @Transactional
    @Override
    public UserDto save(UserDto dto) {
        User user = mapper.toEntity(dto);
        roleRepository.findByName("ROLE_USER").map(role -> {
            user.addRole(role);
            return null;
        }).orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        return mapper.toDto(repository.save(user));

    }

    @Transactional
    @Override
    public UserDto register(RegisterRequest request) {
        // 1. Validaciones de negocio (¿Email repetido? ¿Username ocupado?)
        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateEntityException("User", request.getEmail());
        }

        // 2. Convertir manualmente o con un mapper específico
        User user = new User();
        user.setName(request.getName());
        user.setLastname(request.getLastname());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // 3. ENCRIPTAR 
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 4. Asignar Rol por defecto
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));
        user.addRole(userRole);

        return mapper.toDto(repository.save(user));
    }

    @Override
    public UserDto update(UserDto dto, Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void delete(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public void activate(Long id) {
        throw new UnsupportedOperationException("Unimplemented method 'activate'");
    }

  

}
