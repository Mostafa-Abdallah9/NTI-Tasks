package org.example.springnti.lap1.repositries;

import org.example.springnti.lap1.models.Student;

public class StudentRepositoryImpl1 implements StudentRepository {

    public StudentRepositoryImpl1() {
    }

    @Override
    public Student findById(Long id) {
        return new Student(id,"Mostafa");
    }
}
