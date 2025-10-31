package org.example.model;

import lombok.*;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString
@Component
public class Student
{
    private int id;
    private String name;
    private int age;
    private String dept;

    public int getId() {
        return 0;
    }

    public String getName()
    {
        return null;
    }

    public int getAge() {
        return 0;
    }

    public String getAddress()
    {
        return null;
    }

}
