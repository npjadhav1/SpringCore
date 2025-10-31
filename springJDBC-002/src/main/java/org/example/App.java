package org.example;

import org.example.config.SpringConfiguration;
import org.example.controller.StudentController;
import org.example.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfiguration.class);
        StudentController sc = context.getBean(StudentController.class);
        sc.add(Student.builder()
                .id(101)
                .name("saransh")
                .email("saransh12@gmail.com")
                .address("pune")
                .build());
    }
}
