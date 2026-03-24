package com.billy.techstore.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.billy.techstore.user.entity.Role;
import com.billy.techstore.user.entity.User;
import com.billy.techstore.user.repository.RoleRepository;
import com.billy.techstore.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // 1. Crear roles si no existen
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }

        // 2. Crear un usuario ADMIN por defecto para poder entrar la primera vez
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@techstore.com");
            admin.setName("Admin");
            admin.setLastname("System");
            
            // Asignar el rol que acabamos de crear
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").get();
            Role userRole = roleRepository.findByName("ROLE_USER").get();
            admin.setRoles(List.of(userRole,adminRole));
            
            userRepository.save(admin);
            System.out.println("Usuario admin creado por defecto: admin / admin123");
        }
    }
}
