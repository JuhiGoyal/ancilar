package com.task.EnrollmentAPI.repository;

import com.task.EnrollmentAPI.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentrepo extends JpaRepository<student, Long> {
}
