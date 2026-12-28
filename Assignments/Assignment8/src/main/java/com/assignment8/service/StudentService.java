package com.assignment8.service;

import com.assignment8.model.Student;
import com.assignment8.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final GradeCalculator calculator;

    public StudentService(StudentRepository repository, GradeCalculator calculator) {
        this.repository = repository;
        this.calculator = calculator;
    }

    public Student addStudent(String name, int marks) {
        String grade = calculator.calculateGrade(marks);
        return repository.save(new Student(name, marks, grade));
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}
