package org.example.springnti.lap2;

import org.example.springnti.lap2.controllers.StudentController;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org.example.springnti.lap2")
public class Main {
    public static void main(String[] args) {
        final AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);
        final StudentController controller = context.getBean(StudentController.class);
        System.out.println(controller.getStudent(1l).getName());
    }
}