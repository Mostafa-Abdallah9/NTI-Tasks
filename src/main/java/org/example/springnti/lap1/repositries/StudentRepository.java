package org.example.springnti.lap1.repositries;

import org.example.springnti.lap1.models.Student;

public interface StudentRepository {
      Student findById(Long id);
}
