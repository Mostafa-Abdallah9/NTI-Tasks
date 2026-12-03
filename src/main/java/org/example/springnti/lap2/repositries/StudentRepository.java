package org.example.springnti.lap2.repositries;

import org.example.springnti.lap2.models.Student;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository {
      Student findById(Long id);
}
