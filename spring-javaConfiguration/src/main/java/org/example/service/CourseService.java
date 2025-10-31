package org.example.service;

import org.example.dao.CoarseDao;
import org.example.model.Coarse;

public class CourseService
{
    //courseService is depenent pn CourseDao(dependenc)
    //CoarseDao coarseDao = new CoarseDao();

    CoarseDao coarseDao;
    public CourseService(CoarseDao coarseDao)
    {
        this.coarseDao = coarseDao;
    }
    public void addCourse(Coarse coarse)
    {
        coarseDao.addCourse(coarse);
    }
}
