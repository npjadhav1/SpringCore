package org.example;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString

public class Employee
{
    private int id;
    private String name;
    private int salary;
    private String address;
}
