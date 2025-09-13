package com.task.EnrollmentAPI.service;

import com.task.EnrollmentAPI.entity.course;
import com.task.EnrollmentAPI.repository.courserepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private courserepo courserepo;

    @Override
    public course saveCourse(course c) {
        return courserepo.save(c);
    }

    @Override
    public List<course> fetchCourseDetails() {
        return courserepo.findAll();
    }

    @Override
    public course updateCourse(course c, Long id) {
        Optional<course> existing = courserepo.findById(id);
        if (existing.isPresent()) {
            course cr = existing.get();
            cr.setTitle(c.getTitle());
            cr.setCapacity(c.getCapacity());
            return courserepo.save(cr);
        }
        return null;
    }

    @Override
    public void deleteCourseById(Long id) {
        courserepo.deleteById(id);
    }
}
