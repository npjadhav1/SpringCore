package org.example.controller;

import lombok.AllArgsConstructor;
import org.example.model.Student;
import org.example.service.StudentService;
import org.springframework.stereotype.Controller;

import java.util.List;

@AllArgsConstructor
@Controller
public class StudentController
{
    StudentService studentService;
    public void add(Student student)
    {
          studentService.add(student);
    }
    public void update(Student student)
    {
        studentService.update(student);
    }

    public void delete(int id)
    {
        studentService.delete(id);
    }

    public Student getByIdname(int id)
    {
        return studentService.getByIdname(id);
    }

    public List<Student> getAll()
    {
        return studentService.getAll();
    }
}
