package com.task.EnrollmentAPI.service;

import com.task.EnrollmentAPI.entity.student;
import com.task.EnrollmentAPI.repository.studentrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class StudentServicesImpl implements StudentService {

    @Autowired
    private studentrepo studentrepo;

    @Override
    public student saveStudent(student stud) {
        return studentrepo.save(stud);
    }






//    student saveStudent(student stud);
//    List<student> fetchstudentdetails;
//    student updatestudent(student stud, Long id);
//    void deleteStudentbyId(Long id);



    @Override
    public List<student> fetchStudentDetails() {
        return (List<student>) studentrepo.findAll();
    }

    @Override
    public student updateStudent(student stud, Long id) {
        Optional<student> existing = studentrepo.findById((long) Math.toIntExact(id));
        if (existing.isPresent()) {
            student s = existing.get();
            s.setName(stud.getName());
            s.setEmail(stud.getEmail());
            return studentrepo.save(s);
        }
        return null;
    }

    @Override
    public void deleteStudentById(Long id) {
        studentrepo.deleteById((long) Math.toIntExact(id));
    }
}
