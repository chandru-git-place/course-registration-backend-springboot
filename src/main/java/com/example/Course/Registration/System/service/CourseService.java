package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.model.Course;
import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRepo;
import com.example.Course.Registration.System.repository.CourseregistryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseregistryRepo courseregistryRepo;

    public List<Course> avilableCourses()
    {
    return courseRepo.findAll();
    }

    public List<CourseRegistry> enrolledStudents() {
        return  courseregistryRepo.findAll();
    }

    public void enrollCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name,emailId,courseName);
        courseregistryRepo.save(courseRegistry);
    }
}
