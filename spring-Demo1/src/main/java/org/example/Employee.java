package org.example;
import lombok.*;
import org.springframework.stereotype.Component;

@NoArgsConstructor
@Data
@ToString
@Builder
@Component
public class Employee
{
    private int id;
    private String name;
    private int age;
    private double salary;

    public Employee(int id, String name, int age, double salary)
    {
    }
}
