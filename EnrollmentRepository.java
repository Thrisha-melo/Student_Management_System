package com.example.Student_Management.Repository;

import com.example.Student_Management.Entity.Course;
import com.example.Student_Management.Entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment,Integer> {
    Optional<Enrollment> findByBatchName(String batchName);

}
