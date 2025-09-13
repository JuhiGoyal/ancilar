package com.task.EnrollmentAPI.service;

import com.task.EnrollmentAPI.entity.student;

import java.util.List;

////    Department saveDepartment(Department department);
////
////    // read operation
////    List<Department> fetchDepartmentList();
////
////    // update operation
////    Department updateDepartment(Department department, Long departmentId);
////
////    // delete operation
////    void deleteDepartmentById(Long departmentId);
//    student saveStudent(student stud);
//    List<student> fetchstudentdetails;
//    student updatestudent(student stud, Long id);
//    void deleteStudentbyId(Long id);
//    @Override
//}




public interface StudentService {
    student saveStudent(student stud);
    List<student> fetchStudentDetails();
    student updateStudent(student stud, Long id);
    void deleteStudentById(Long id);
}



