package org.example.springnti.lap2.services;

import org.example.springnti.lap2.models.Student;
import org.example.springnti.lap2.models.StudentStatus;
import org.example.springnti.lap2.repositries.StudentRepository;
import org.example.springnti.lap2.repositries.StudentRepositoryImpl1;
import org.example.springnti.lap2.repositries.StudentRepositoryImpl2;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StudentService {
    /**
     * By Using specific bean @Qualifier
     */
//    private final StudentRepository studentRepository;
//
//    @Autowired
//    public StudentService(@Qualifier("studentRepositoryImpl1") StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }
//
//    public StudentService( StudentRepository studentRepository,String s) {
//        this.studentRepository = studentRepository;
//
//    }
//
//    public Student getStudent(Long id) {
//        return studentRepository.findById(id);
//    }

/**
 * By Using List
 */
//    private final List<StudentRepository> studentRepository;
//
//    @Autowired
//    public StudentService(List<StudentRepository> studentRepository) {
//        this.studentRepository = studentRepository;
//    }
//
//        public Student getStudent(Long id) {
//        return studentRepository.get(0).findById(id);
//    }

/**
 * By Using ApplicationContext
 */
//    private final ApplicationContext context;
//
//    @Autowired
//    public StudentService(ApplicationContext context) {
//        this.context = context;
//    }
//
//    public Student getStudent(Long id) {
//        final StudentRepository studentRepository = context.getBean("studentRepositoryImpl1",StudentRepository.class);
//        return studentRepository.findById(id);
//    }

    /**
     * By Using Map
     */
//    private final Map<StudentStatus,StudentRepository> studentRepository;
//
//    @Autowired
//    public StudentService(StudentRepositoryImpl1 studentRepositoryImpl1, StudentRepositoryImpl2 studentRepositoryImpl2) {
//        Map<StudentStatus, StudentRepository> studentRepository1;
//        studentRepository1 = new EnumMap<>(StudentStatus.class);
//       studentRepository1.put(StudentStatus.Active , studentRepositoryImpl1);
//       studentRepository1.put(StudentStatus.NonActive,studentRepositoryImpl2);
//        studentRepository = studentRepository1;
//    }
//
//    public Student getStudent(Long id) {
//        return studentRepository.get(StudentStatus.NonActive).findById(id);
//    }

    /**
     * By Using Object Provider
     */
        private final ObjectProvider<StudentRepository> studentRepository;

    @Autowired
    public StudentService(@Qualifier("studentRepositoryImpl1") ObjectProvider<StudentRepository> studentRepository) {
    this.studentRepository = studentRepository;
    }

    public Student getStudent(final Long id) {
//        return studentRepository.getObject().findById(id);
          return studentRepository.getIfAvailable().findById(id);
    }
}
