package com.billy.techstore.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.billy.techstore.brand.entity.Brand;
import com.billy.techstore.brand.repository.BrandRepository;
import com.billy.techstore.category.entity.Category;
import com.billy.techstore.category.repository.CategoryRepository;
import com.billy.techstore.product.entity.Product;
import com.billy.techstore.product.repository.ProductRepository;
import com.billy.techstore.user.entity.Role;
import com.billy.techstore.user.entity.User;
import com.billy.techstore.user.repository.RoleRepository;
import com.billy.techstore.user.repository.UserRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    @Override
    public void run(String... args) throws Exception {
        // 1. Crear roles si no existen
        if (roleRepository.count() == 0) {
            roleSeeder();
        }

        // 2. Crear un usuario ADMIN por defecto al ejecutar la app por primera vez
        if (userRepository.findByUsername("admin").isEmpty()) {
            adminUserSeeder();
        }

        // 3. Crear marcas si no existen
        if (brandRepository.count() == 0) {
            brandsSeeder();
        }

        // 4. Crear categorias si no existen
        if (categoryRepository.count() == 0) {
            categoriesSeeder();
        }

        // 5. Crear productos si no existen
        if (productRepository.count() == 0) {
            productsSeeder();
        }
    }

    private void roleSeeder() {
        Role adminRole = new Role();
        adminRole.setName("ROLE_ADMIN");
        Role userRole = new Role();
        userRole.setName("ROLE_USER");

        roleRepository.saveAll(List.of(userRole, adminRole));
    }

    private void adminUserSeeder() {
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setEmail("admin@techstore.com");
        admin.setName("Admin");
        admin.setLastname("System");

        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseThrow(() -> new RuntimeException("Error: Role ADMIN no encontrado."));
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Error: Role USER no encontrado."));
        admin.setRoles(List.of(userRole, adminRole));

        userRepository.save(admin);
        System.out.println("Usuario admin creado por defecto: admin / admin123");
    }

    private void brandsSeeder() {
        InputStream inputStream = getClass().getResourceAsStream("/seeds/brands.json");
        try {
            List<Brand> brands = objectMapper.readValue(inputStream, new TypeReference<List<Brand>>() {
            });
            brandRepository.saveAll(brands);
            System.out.println("----[SEED]---- Brands importados desde JSON con éxito.");
        } catch (IOException e) {
            System.err.println("Error al leer brands.json: " + e.getMessage());
        }
    }

    private void categoriesSeeder() {
        InputStream inputStream = getClass().getResourceAsStream("/seeds/categories.json");
        try {
            List<Category> categories = objectMapper.readValue(inputStream, new TypeReference<List<Category>>() {
            });
            categoryRepository.saveAll(categories);
            System.out.println("----[SEED]---- Categories importados desde JSON con éxito.");
        } catch (IOException e) {
            System.err.println("Error al leer categories.json: " + e.getMessage());
        }
    }

    private void productsSeeder() {
        InputStream inputStream = getClass().getResourceAsStream("/seeds/products.json");
        try {
            List<Product> products = objectMapper.readValue(inputStream, new TypeReference<List<Product>>() {
            });

            products.forEach(product -> {
                if (product.getBrand() != null && product.getBrand().getId() != null) {
                    brandRepository.findById(product.getBrand().getId()).ifPresent(product::setBrand);
                }
                if (product.getCategory() != null && product.getCategory().getId() != null) {
                    categoryRepository.findById(product.getCategory().getId()).ifPresent(product::setCategory);
                }
            });

            productRepository.saveAll(products);
            System.out.println("----[SEED]---- Products importados desde JSON con éxito.");
        } catch (IOException e) {
            System.err.println("Error al leer products.json: " + e.getMessage());
        }
    }

}
