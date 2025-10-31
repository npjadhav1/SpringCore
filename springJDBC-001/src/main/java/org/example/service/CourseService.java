package org.example.service;

import org.example.dao.CourseDao;
import org.example.model.Course;

import java.util.List;

public class CourseService
{
    private CourseDao courseDao;

    public void add(Course course){
        courseDao.add(course);
    }
    public void update(Course course){
        courseDao.update(course);
    }
    public void delete(Course course){
        courseDao.delete(course);
    }
    public Course findById(int id){
        return courseDao.findById(id);
    }
    public List<Course> findAll()
    {
        return courseDao.findAll();
    }
}
