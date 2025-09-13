package com.task.EnrollmentAPI.controller;

import com.task.EnrollmentAPI.entity.student;
import com.task.EnrollmentAPI.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public student saveStudent(@RequestBody student stud) {
        return studentService.saveStudent(stud);
    }

    @GetMapping
    public List<student> getAllStudents() {
        return studentService.fetchStudentDetails();
    }

    @PutMapping("/{id}")
    public student updateStudent(@RequestBody student stud, @PathVariable Long id) {
        return studentService.updateStudent(stud, id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudentById(id);
        return "Student deleted with id: " + id;
    }
}
