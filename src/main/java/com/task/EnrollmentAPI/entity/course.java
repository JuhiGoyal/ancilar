package com.task.EnrollmentAPI.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class course {
    //id: string, title: string, capacity: number, enrolledCount: number }
    @Id
            @GeneratedValue(strategy = GenerationType.AUTO)
    String id;
    String title;
    int capacity;
    int enrolledCount;
}
