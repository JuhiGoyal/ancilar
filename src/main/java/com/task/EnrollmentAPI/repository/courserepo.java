package com.task.EnrollmentAPI.repository;

import com.task.EnrollmentAPI.entity.course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courserepo extends JpaRepository<course, Long> {
}
