package org.example.service;

import lombok.AllArgsConstructor;
import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class StudentService
{
    private StudentDao studentDao;

    public void add(Student student)
    {
        studentDao.add(student);
    }
}
