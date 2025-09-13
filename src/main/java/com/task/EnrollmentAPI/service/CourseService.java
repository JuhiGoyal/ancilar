package com.task.EnrollmentAPI.service;

import com.task.EnrollmentAPI.entity.course;
import java.util.List;

public interface CourseService {
    course saveCourse(course c);
    List<course> fetchCourseDetails();
    course updateCourse(course c, Long id);
    void deleteCourseById(Long id);
}
