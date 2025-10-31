package org.example.controller;

import org.example.model.Student;
import org.example.service.StudentService;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController
{
    private StudentService studentService;

    public void add(Student student)
    {
        studentService.add(student);
    }

}
