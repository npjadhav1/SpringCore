package org.example.controller;

import org.example.model.Course;
import org.example.service.CourseService;

import java.util.List;

public class CourseController
{
    private CourseService courseService;

    public void add(Course course){
           courseService.add(course);
    }
    public void update(Course course){
           courseService.update(course);
    }
    public void delete(Course course){
           courseService.delete(course);
    }
    public Course findById(int id){
           return courseService.findById(id);
    }
    public List<Course> findAll()
    {
           return courseService.findAll();
    }

}
