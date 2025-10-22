package com.example.Student_Management.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="teacher")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String name;
    private String address;
    private String phoneNo;
}
