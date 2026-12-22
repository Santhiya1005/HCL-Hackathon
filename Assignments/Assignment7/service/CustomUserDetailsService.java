package com.example.security.service;

import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        if (username.equals("admin")) {
            return new User(
                    "admin",
                    "{noop}admin123",
                    List.of(new SimpleGrantedAuthority("ROLE_ADMIN"))
            );
        }

        if (username.equals("student")) {
            return new User(
                    "student",
                    "{noop}student123",
                    List.of(new SimpleGrantedAuthority("ROLE_STUDENT"))
            );
        }

        throw new UsernameNotFoundException("User not found");
    }
}
