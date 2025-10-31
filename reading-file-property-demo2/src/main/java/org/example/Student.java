package org.example;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString
@Component
@PropertySource("classpath:application.properties")
public class Student
{
    //@Value("101")
    @Value("${student.id}")
    private int id;

    //@Value("Nikita")
@Value("${student.name}")
    private String name;

    //@Value("90000")
    @Value("${student.salary}")
    private int salary;

    //@Value("pune")
    @Value("${student.address}")
    private String address;


//    private int id;
//    private String name;
//    private int salary;
//    private String address;

}
