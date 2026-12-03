package org.example.springnti.lap1;

import org.example.springnti.lap1.controllers.StudentController;
import org.example.springnti.lap1.models.Student;
import org.example.springnti.lap1.repositries.StudentRepositoryImpl1;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

public class Main {
    public static void main(String[] args) {
        /**
         * By using GenericApplicationContext
         */
//        final ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        final StudentController controller = context.getBean("studentController", StudentController.class);
//        final Student student = controller.getStudent(1L);
//        System.out.println(student.getId());
//        System.out.println(student.getName());
//        ((ClassPathXmlApplicationContext) context).close();

        /**
 * By using GenericApplicationContext
 */
        final GenericApplicationContext context = new GenericApplicationContext();
        final XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(context);
        reader.loadBeanDefinitions("applicationContext.xml");
        context.registerBean("studentController", StudentController.class);
        context.refresh();
        final StudentController controller = context.getBean("studentController", StudentController.class);
        final Student student = controller.getStudent(1L);
        System.out.println(student.getName());
        context.close();

    }
}
