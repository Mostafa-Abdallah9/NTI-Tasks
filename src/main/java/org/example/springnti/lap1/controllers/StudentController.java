package org.example.springnti.lap1.controllers;

import org.example.springnti.lap1.models.Student;
import org.example.springnti.lap1.services.StudentService;

public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public Student getStudent(Long id) {
        return studentService.getStudent(id);
    }
}
