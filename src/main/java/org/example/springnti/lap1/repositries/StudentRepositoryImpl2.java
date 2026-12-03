package org.example.springnti.lap1.repositries;

import org.example.springnti.lap1.models.Student;

public class StudentRepositoryImpl2 implements StudentRepository {

    public StudentRepositoryImpl2() {
    }

    @Override
    public Student findById(Long id) {
        return new Student(id, "Ahmed");
    }
}
