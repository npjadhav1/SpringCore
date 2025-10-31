package org.example;
import org.example.configuration.SpringCfg;
import org.example.controller.StudentController;
import org.example.model.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContextExtensionsKt;

public class App
{
    public static void main( String[] args )
    {
        Student student = Student.builder()
                        .id(101)
                                .name("abc")
                                        .age(20)
                                                .dept("coe").build();

        ApplicationContext context = new AnnotationConfigApplicationContext(SpringCfg.class);
        StudentController studentController = context.getBean(StudentController.class);
        studentController.addStudent(student);
        System.out.println( "Hello World!" );
    }
}
