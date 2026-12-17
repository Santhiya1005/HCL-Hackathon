
package com.example.security.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api")
public class SecurityController {

    // Public endpoint
    @GetMapping("/health")
    public String health() {
        return "Application is running!";
    }

    // Authenticated endpoint
    @GetMapping("/profile")
    public String profile() {
        return "Welcome! You are authenticated.";
    }

    // ADMIN-only endpoint
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public String admin() {
        return "Welcome Admin! Access granted.";
    }
}
