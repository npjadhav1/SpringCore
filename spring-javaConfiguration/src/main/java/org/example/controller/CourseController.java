package org.example.controller;

import org.example.model.Coarse;
import org.example.service.CourseService;

public class CourseController
{
    //courseController is dependent on courseService(dependenc)
    //CourseService courseService = new CourseService();

    CourseService courseService;;

    public CourseController(CourseService courseService)
    {
        this.courseService = courseService;
    }
    public void addCourse(Coarse coarse)
    {
     courseService.addCourse(coarse);
    }
}
