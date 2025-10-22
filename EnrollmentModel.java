package com.example.Student_Management.Model;

import com.example.Student_Management.Entity.Batch;
import com.example.Student_Management.Entity.StudentDetails;

import lombok.Data;

@Data
public class EnrollmentModel {

    private  int StudentId;
    private int BatchId;

    private String batchName;
    private String joinDate;
    private  int fee;
}
