package org.example.springnti;

import org.example.springnti.lap3.controllers.StudentController;
import org.example.springnti.lap3.repositries.StudentRepositoryImpl1;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
//@ComponentScan(basePackages = "org.example.springnti")
@ComponentScan(
        basePackages = "org.example.springnti",
        includeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = StudentRepositoryImpl1.class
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



//        final ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        StudentController controller =
//                context.getBean("studentController", StudentController.class);
//
//        Student student = controller.getStudent(1L);
//
//        System.out.println(student.getId());
//        System.out.println(student.getName());

//        final var context = new GenericApplicationContext();
//
//
//         context.registerBean("studentController", StudentRepositoryImpl1.class);
//
//           StudentRepositoryImpl1 studentRepository= context.getBean("studentRepositoryImpl", StudentRepositoryImpl1.class);
//        StudentService studentService= context.getBean("studentService", StudentService.class);
//        StudentController studentController= context.getBean("studentController", StudentController.class);
//        context.refresh();
//        Student student = studentController.getStudent(1L);
//
//        System.out.println(student.getId());
//        System.out.println(student.getName());


        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);

        StudentController controller = context.getBean(StudentController.class);

        System.out.println(controller.getStudent(1l).getName());

    }
}
