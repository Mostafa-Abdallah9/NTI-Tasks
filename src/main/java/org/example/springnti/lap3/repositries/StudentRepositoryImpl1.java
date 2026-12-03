package org.example.springnti.lap3.repositries;

import org.example.springnti.lap3.models.Student;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Repository;

@Lazy
@Order(2)
@Repository
public class StudentRepositoryImpl1 implements StudentRepository {

    public StudentRepositoryImpl1() {
        System.out.println("initialization StudentRepositoryImpl1");
    }

    @Override
    public Student findById(Long id) {
        return new Student(id,"Mostafa");
    }
}
