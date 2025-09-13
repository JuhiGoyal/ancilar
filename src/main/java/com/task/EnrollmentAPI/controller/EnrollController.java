package com.task.EnrollmentAPI.controller;

import com.task.EnrollmentAPI.entity.student;
import com.task.EnrollmentAPI.entity.course;
import com.task.EnrollmentAPI.repository.studentrepo;
import com.task.EnrollmentAPI.repository.courserepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class EnrollController {

    @Autowired
    private studentrepo studentrepo;

    @Autowired
    private courserepo courserepo;

    private final Map<Long, Set<Long>> studentToCourses = new HashMap<>();
    private final Map<Long, Set<Long>> courseToStudents = new HashMap<>();

    static class EnrollRequest {
        public Long studentId;
        public Long courseId;
    }

    @PostMapping("/enroll")
    public String enroll(@RequestBody EnrollRequest req) {
        Optional<student> s = studentrepo.findById(req.studentId);
        Optional<course> c = courserepo.findById(req.courseId);
        if (s.isEmpty() || c.isEmpty()) return "student or course not found";
        course courseObj = c.get();
        if (courseObj.getEnrolledCount() >= courseObj.getCapacity()) return "course full";
        studentToCourses.putIfAbsent(req.studentId, new HashSet<>());
        courseToStudents.putIfAbsent(req.courseId, new HashSet<>());
        if (!studentToCourses.get(req.studentId).add(req.courseId)) return "already enrolled";
        courseToStudents.get(req.courseId).add(req.studentId);
        courseObj.setEnrolledCount(courseObj.getEnrolledCount() + 1);
        courserepo.save(courseObj);
        return "enrolled successfully";
    }

    @GetMapping("/students/{id}/courses")
    public List<course> getCoursesForStudent(@PathVariable Long id) {
        Set<Long> courseIds = studentToCourses.getOrDefault(id, Collections.emptySet());
        List<course> list = new ArrayList<>();
        for (Long cid : courseIds) courserepo.findById(cid).ifPresent(list::add);
        return list;
    }

    @GetMapping("/courses/{id}/students")
    public List<student> getStudentsForCourse(@PathVariable Long id) {
        Set<Long> studentIds = courseToStudents.getOrDefault(id, Collections.emptySet());
        List<student> list = new ArrayList<>();
        for (Long sid : studentIds) studentrepo.findById(sid).ifPresent(list::add);
        return list;
    }

    static class UnenrollRequest {
        public Long studentId;
        public Long courseId;
    }

    @DeleteMapping("/unenroll")
    public String unenroll(@RequestBody UnenrollRequest req) {
        Optional<student> s = studentrepo.findById(req.studentId);
        Optional<course> c = courserepo.findById(req.courseId);
        if (s.isEmpty() || c.isEmpty()) return "student or course not found";
        if (!studentToCourses.containsKey(req.studentId) ||
                !studentToCourses.get(req.studentId).remove(req.courseId)) return "enrollment not found";
        courseToStudents.get(req.courseId).remove(req.studentId);
        course courseObj = c.get();
        if (courseObj.getEnrolledCount() > 0) {
            courseObj.setEnrolledCount(courseObj.getEnrolledCount() - 1);
            courserepo.save(courseObj);
        }
        return "unenrolled successfully";
    }
}
