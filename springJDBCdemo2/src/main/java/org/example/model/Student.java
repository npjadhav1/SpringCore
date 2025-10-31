package org.example.model;

import lombok.*;

@AllArgsConstructor
@Builder
@Data
@ToString
@NoArgsConstructor
public class Student
{
    private int id;
    private String name;
    private int age;
    private String dept;
}
