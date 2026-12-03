package org.example.springnti.lap2.configs;//package org.example.springnti.lap3.configs;
//
//import org.example.springnti.lap3.controllers.StudentController;
//import org.example.springnti.lap3.repositries.StudentRepository;
//import org.example.springnti.lap3.repositries.StudentRepositoryImpl1;
//import org.example.springnti.lap3.services.StudentService;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class StudentConfiguration {
//    @Bean
//    public StudentRepository studentRepository() {
//        return new StudentRepositoryImpl1();
//    }
//
//    @Bean
//    public StudentService studentService(
//            StudentRepository studentRepository) {
//
//        return new StudentService(studentRepository);
//    }
//
//    @Bean
//    public StudentController studentController(
//            StudentService studentService) {
//
//        return new StudentController(studentService);
//    }
//}
