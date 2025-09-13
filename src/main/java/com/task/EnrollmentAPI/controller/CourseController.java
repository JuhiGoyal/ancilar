package com.task.EnrollmentAPI.controller;

import com.task.EnrollmentAPI.entity.course;
import com.task.EnrollmentAPI.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping
    public course saveCourse(@RequestBody course c) {
        return courseService.saveCourse(c);
    }

    @GetMapping
    public List<course> getAllCourses() {
        return courseService.fetchCourseDetails();
    }

    @PutMapping("/{id}")
    public course updateCourse(@RequestBody course c, @PathVariable Long id) {
        return courseService.updateCourse(c, id);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourseById(id);
        return "Course deleted with id: " + id;
    }
}
