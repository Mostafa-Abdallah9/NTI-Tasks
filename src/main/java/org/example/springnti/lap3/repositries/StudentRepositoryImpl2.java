package org.example.springnti.lap3.repositries;

import org.example.springnti.lap3.models.Student;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Repository;

@Lazy
@Order(1)
@Repository
public class StudentRepositoryImpl2 implements StudentRepository {

    public StudentRepositoryImpl2() {
        System.out.println("initialization StudentRepositoryImpl2");
    }

    @Override
    public Student findById(Long id) {
        return new Student(id, "Ahmed");
    }
}
