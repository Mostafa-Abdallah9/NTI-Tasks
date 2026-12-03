package org.example.springnti.lap3.services;

import org.example.springnti.lap3.models.Student;
import org.example.springnti.lap3.repositries.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(@Qualifier("studentRepositoryImpl1") StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id);
    }
}
