package com.assignment8.controller;

import com.assignment8.model.Student;
import com.assignment8.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student addStudent(@RequestBody StudentRequest request) {
        return service.addStudent(request.name(), request.marks());
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    public record StudentRequest(String name, int marks) {}
}
