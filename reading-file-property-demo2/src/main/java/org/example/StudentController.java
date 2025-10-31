package org.example;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import static java.lang.System.out;

@Component
@AllArgsConstructor
@PropertySource("classpath:application.properties")
public class StudentController
{
    @Autowired
    Environment environment;
    public void readStudentDetails()
    {
        System.out.println("id: " + environment.getProperty("student.id"));
        System.out.println("name: " + environment.getProperty("student.name"));
        System.out.println("salary: " + environment.getProperty("student.salary"));
        System.out.println("address: " + environment.getProperty("student.address"));
    }
}
