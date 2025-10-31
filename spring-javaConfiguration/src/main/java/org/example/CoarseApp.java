package org.example;

import org.example.model.Coarse;
import org.example.controller.CourseController;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CoarseApp
{
    public static void main(String[] args) throws InterruptedException {
        // Using Spring object creation
        org.example.ApplicationContext context = new org.example.ClassPathXmlApplicationContext("spring.cfg.xml"); // Specify your Spring configuration file

        CourseController courseController = context.getBean("courseController",CourseController.class);

        courseController.addCourse(Coarse.builder().id(101L).name("spring").build()); // Provide a value for the ID

    }
}