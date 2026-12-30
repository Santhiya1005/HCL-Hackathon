package com.day37.books.service;

import com.day37.books.entity.Role;
import com.day37.books.entity.UserAccount;
import com.day37.books.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
public class AuthService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository repository,
                       PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public Map<String, String> register(String username, String password) {

        if (repository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username already exists");
        }

        UserAccount user = new UserAccount(
                username,
                passwordEncoder.encode(password),
                Set.of(Role.USER)
        );

        repository.save(user);

        return Map.of(
                "message", "User registered successfully",
                "username", username,
                "role", "USER"
        );
    }
}
