package org.example.service;

import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService
{
    @Autowired
    StudentDao studentDao = new StudentDao();
    public void addStudent(Student student)
    {
        studentDao.addStudent(student);
    }
}
