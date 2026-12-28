package com.assignment8.service;

import com.assignment8.model.Student;
import com.assignment8.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository repository;

    @Mock
    private GradeCalculator calculator;

    @InjectMocks
    private StudentService service;

    @Test
    void shouldSaveStudentWithCalculatedGrade() {
        when(calculator.calculateGrade(80)).thenReturn("DISTINCTION");

        when(repository.save(any(Student.class))).thenAnswer(invocation -> {
            Student student = invocation.getArgument(0);
            student.setId(1L);
            return student;
        });

        Student result = service.addStudent("Arun", 80);

        assertEquals(1L, result.getId());
        assertEquals("Arun", result.getName());
        assertEquals("DISTINCTION", result.getGrade());

        verify(calculator).calculateGrade(80);
        verify(repository).save(any(Student.class));
    }
}
