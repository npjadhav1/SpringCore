package org.example;

import org.example.config.SpringConfiguration;
import org.example.controller.StudentController;
import org.example.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class App extends NullPointerException
{
    public static void main( String[] args )
    {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfiguration.class);
        StudentController sc = context.getBean(StudentController.class);
//        sc.update(Student.builder()
//                .id(1)
//                .name("Nita")
//                .age(20)
//                .dept("coe")
//                .build());

//        Scanner scanner = new Scanner(System.in);
//        System.out.println("Enter the id of student");
//        int id = scanner.nextInt();
//        sc.delete(105);

        Student student = sc.getByIdname(102);
        System.out.println(student);
        List<Student> studentList = sc.getAll();
    }
}
