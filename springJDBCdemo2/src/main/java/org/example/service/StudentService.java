package org.example.service;

import lombok.AllArgsConstructor;
import org.example.dao.StudentDao;
import org.example.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class StudentService
{
    StudentDao studentDao;
    public void add(Student student)
    {
        studentDao.add(student);
    }

    public void update(Student student)
    {
        studentDao.update(student);
    }

    public void delete(int id)
    {
        studentDao.delete(id);
    }

    public Student getByIdname(int id)
    {
        return studentDao.getByIdname(id);
    }

    public List<Student> getAll()
    {
        return studentDao.getAll();
    }
}
