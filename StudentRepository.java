package com.example.Student_Management.Repository;

import com.example.Student_Management.Entity.StudentDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<StudentDetails,Integer> {
Optional<StudentDetails> findByName(String name);
}
