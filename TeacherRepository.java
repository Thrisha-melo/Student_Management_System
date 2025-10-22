package com.example.Student_Management.Repository;


import com.example.Student_Management.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher,Integer> {

        Optional<Teacher> findByName(String name);
}
