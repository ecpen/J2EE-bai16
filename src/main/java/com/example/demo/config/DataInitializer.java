package com.example.demo.config;

import com.example.demo.model.Category;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository, UserRepository userRepository,
                                       CategoryRepository categoryRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Tạo roles nếu chưa có
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_ADMIN")));
            Role userRole = roleRepository.findByName("ROLE_USER")
                    .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

            // Tạo admin user nếu chưa có
            if (!userRepository.existsByUsername("admin")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setEmail("admin@example.com");
                admin.setEnabled(true);
                admin.setRoles(Set.of(adminRole, userRole));
                userRepository.save(admin);
            }

            // Tạo categories mặc định
            if (categoryRepository.count() == 0) {
                categoryRepository.save(new Category("Điện thoại"));
                categoryRepository.save(new Category("Laptop"));
                categoryRepository.save(new Category("Máy tính bảng"));
                categoryRepository.save(new Category("Phụ kiện"));
            }
        };
    }
}
