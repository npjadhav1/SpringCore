package org.example.controller;

import org.example.model.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class StudentController
{
    @Autowired
    StudentService studentService = new StudentService();
    public void addStudent(Student student)
    {
           studentService.addStudent(student);
    }
}
