package org.example.springnti.lap1.services;

import org.example.springnti.lap1.models.Student;
import org.example.springnti.lap1.repositries.StudentRepository;
import org.springframework.beans.factory.annotation.Qualifier;

public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id);
    }
}
