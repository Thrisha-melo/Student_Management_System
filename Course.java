package com.example.Student_Management.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;

@Data
@Entity
@Table(name="course")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String syllabus;
    private String duration;
    @OneToMany(mappedBy = "course")
    private Set<Batch>batches;
}
