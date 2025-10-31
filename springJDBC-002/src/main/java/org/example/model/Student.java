package org.example.model;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@ToString
public class Student
{
     private int id;
     private String name;
     private String email;
     private String address;


     public long getId() {
          return id;
     }

     public String getName()
     {
          return name;
     }

     public String getEmail()
     {
          return email;
     }

     public String getAddress()
     {
          return address;
     }
}
