package com.example.Student_Management.Repository;

import com.example.Student_Management.Entity.Course;
import com.example.Student_Management.Entity.StudentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course,Integer> {
    Optional<Course> findByName(String name);
}
