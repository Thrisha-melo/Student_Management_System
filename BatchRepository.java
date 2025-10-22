package com.example.Student_Management.Repository;

import com.example.Student_Management.Entity.Batch;
import com.example.Student_Management.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BatchRepository extends JpaRepository<Batch,Integer> {
    Optional<Batch> findByName(String name);
}
