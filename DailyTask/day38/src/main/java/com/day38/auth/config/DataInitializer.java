package com.day38.auth.config;

import com.day38.auth.entity.Role;
import com.day38.auth.entity.UserAccount;
import com.day38.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedUsers(UserRepository repository, PasswordEncoder encoder) {
        return args -> {
            if (!repository.existsByUsername("admin")) {
                UserAccount admin = new UserAccount();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                repository.save(admin);
            }

            if (!repository.existsByUsername("student")) {
                UserAccount student = new UserAccount();
                student.setUsername("student");
                student.setPassword(encoder.encode("student123"));
                student.setRole(Role.USER);
                repository.save(student);
            }
        };
    }
}
