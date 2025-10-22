package com.example.Student_Management.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "batch")
public class Batch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Column(name = "course_id", insertable = false, updatable = false)
    private int courseId;

    private String startDate;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @OneToMany(mappedBy = "batch", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private java.util.List<Enrollment> enrollments;

}

