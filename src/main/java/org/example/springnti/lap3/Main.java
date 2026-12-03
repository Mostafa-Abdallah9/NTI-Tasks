package org.example.springnti.lap3;

import org.example.springnti.lap3.controllers.StudentController;
import org.example.springnti.lap3.repositries.StudentRepositoryImpl1;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;
import org.springframework.stereotype.Controller;

@Configuration
//@ComponentScan(basePackages = "org.example.springnti")
@ComponentScan(
        basePackages = "org.example.springnti.lap3",
        includeFilters = @ComponentScan.Filter(
                type = FilterType.REGEX,
                classes = Controller.class
        )
//        useDefaultFilters = false

)

//@ComponentScan(
//        basePackages = "org.example.springnti",
//        includeFilters = @ComponentScan.Filter(
//                type = FilterType.ANNOTATION,
//                classes = Repository.class
//        ),
//        useDefaultFilters = true
//
//)
public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);

        StudentController controller = context.getBean(StudentController.class);

        System.out.println(controller.getStudent(1l).getName());

    }
}
