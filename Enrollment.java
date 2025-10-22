package com.example.Student_Management.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "enrollment")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int enrolId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private StudentDetails std;

    @ManyToOne
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    private String batchName;
    private String joinDate;
    private int fee;
}
