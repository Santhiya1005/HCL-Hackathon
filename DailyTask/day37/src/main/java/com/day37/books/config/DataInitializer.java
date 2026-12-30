package com.day37.books.config;

import com.day37.books.entity.Book;
import com.day37.books.entity.Role;
import com.day37.books.entity.UserAccount;
import com.day37.books.repository.BookRepository;
import com.day37.books.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initializeData(
            UserRepository userRepository,
            BookRepository bookRepository,
            PasswordEncoder encoder) {

        return args -> {

            if (!userRepository.existsByUsername("admin")) {
                userRepository.save(new UserAccount(
                        "admin",
                        encoder.encode("admin123"),
                        Set.of(Role.ADMIN)
                ));
            }

            if (!userRepository.existsByUsername("student")) {
                userRepository.save(new UserAccount(
                        "student",
                        encoder.encode("student123"),
                        Set.of(Role.USER)
                ));
            }

            if (bookRepository.count() == 0) {
                bookRepository.save(new Book(
                        "Clean Code", "Robert C. Martin"));

                bookRepository.save(new Book(
                        "Effective Java", "Joshua Bloch"));
            }

            System.out.println("Sample users and books initialized.");
        };
    }
}
