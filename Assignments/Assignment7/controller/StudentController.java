package com.example.security.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class StudentController {

    // Public endpoint
    @GetMapping("/public/hello")
    public String publicHello() {
        return "Welcome! This is a public endpoint.";
    }

    // ADMIN only
    @GetMapping("/students/all")
    public List<String> getAllStudents() {

        return List.of(
                "Santhiya",
                "Arun",
                "Priya"
        );
    }

    // ADMIN and STUDENT
    @GetMapping("/students/me")
    public Map<String, String> getMyDetails(
            Authentication authentication) {

        return Map.of(
                "username", authentication.getName(),
                "message", "Welcome to your student profile"
        );
    }
}
