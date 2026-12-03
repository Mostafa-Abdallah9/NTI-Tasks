package org.example.springnti.lap3.controllers;

import org.example.springnti.lap3.models.Student;
import org.example.springnti.lap3.services.StudentService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

//@Controller
public class StudentController {
    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    public Student getStudent(Long id) {
        return studentService.getStudent(id);
    }
}
