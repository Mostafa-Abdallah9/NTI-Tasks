package org.example.springnti.lap3.repositries;

import org.example.springnti.lap3.models.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository {
      Student findById(Long id);
}
