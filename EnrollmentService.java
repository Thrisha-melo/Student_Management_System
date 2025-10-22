package com.example.Student_Management.Service;

import com.example.Student_Management.Entity.Batch;
import com.example.Student_Management.Entity.Enrollment;
import com.example.Student_Management.Entity.StudentDetails;
import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.EnrollmentModel;
import com.example.Student_Management.Repository.BatchRepository;
import com.example.Student_Management.Repository.EnrollmentRepository;
import com.example.Student_Management.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private BatchRepository batchRepository;

    public ApiResponse<List<EnrollmentModel>> getAll() {
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        List<EnrollmentModel> modelList = new ArrayList<>();
        for (Enrollment e : enrollments) {
            modelList.add(convertToModel(e));
        }
        return ApiResponse.success(modelList);
    }

    public ApiResponse<EnrollmentModel> create(EnrollmentModel model) {
        try {
            Enrollment enrollment = new Enrollment();

            StudentDetails student = studentRepository.findById(model.getStudentId())
                    .orElseThrow(() -> new RuntimeException("Student not found with id: " + model.getStudentId()));

            Batch batch = batchRepository.findById(model.getBatchId())
                    .orElseThrow(() -> new RuntimeException("Batch not found with id: " + model.getBatchId()));

            enrollment.setStd(student);
            enrollment.setBatch(batch);
            enrollment.setBatchName(batch.getName()); // Optional field
            enrollment.setJoinDate(model.getJoinDate());
            enrollment.setFee(model.getFee());

            Enrollment saved = enrollmentRepository.save(enrollment);
            return ApiResponse.success(convertToModel(saved));
        } catch (Exception e) {
            return ApiResponse.error("Error while creating enrollment: " + e.getMessage());
        }
    }

    public ApiResponse<Optional<EnrollmentModel>> getById(int id) {
        Optional<Enrollment> data = enrollmentRepository.findById(id);
        return data.map(enrollment -> ApiResponse.success(Optional.of(convertToModel(enrollment))))
                .orElseGet(() -> ApiResponse.error("Enrollment not found with id: " + id));
    }

    public ApiResponse<EnrollmentModel> update(int id, EnrollmentModel model) {
        Optional<Enrollment> optionalEnrollment = enrollmentRepository.findById(id);
        if (optionalEnrollment.isPresent()) {
            try {
                Enrollment e = optionalEnrollment.get();
                e.setJoinDate(model.getJoinDate());
                e.setFee(model.getFee());

                StudentDetails student = studentRepository.findById(model.getStudentId())
                        .orElseThrow(() -> new RuntimeException("Student not found with id: " + model.getStudentId()));

                Batch batch = batchRepository.findById(model.getBatchId())
                        .orElseThrow(() -> new RuntimeException("Batch not found with id: " + model.getBatchId()));

                e.setStd(student);
                e.setBatch(batch);
                e.setBatchName(batch.getName()); // Always update to the correct batch name

                Enrollment updated = enrollmentRepository.save(e);
                return ApiResponse.success(convertToModel(updated));
            } catch (Exception e) {
                return ApiResponse.error("Error while updating enrollment: " + e.getMessage());
            }
        } else {
            return ApiResponse.error("Enrollment not found with id: " + id);
        }
    }

    public ApiResponse<String> delete(int id) {
        if (enrollmentRepository.existsById(id)) {
            enrollmentRepository.deleteById(id);
            return ApiResponse.success("Enrollment deleted successfully");
        } else {
            return ApiResponse.error("Enrollment not found with id: " + id);
        }
    }

    public ApiResponse<Optional<EnrollmentModel>> searchByBatchName(String name) {
        Optional<Enrollment> enrollment = enrollmentRepository.findByBatchName(name);
        return enrollment.map(value -> ApiResponse.success(Optional.of(convertToModel(value))))
                .orElseGet(() -> ApiResponse.error("Enrollment with batch name '" + name + "' not found"));
    }

    private EnrollmentModel convertToModel(Enrollment e) {
        EnrollmentModel model = new EnrollmentModel();
        model.setStudentId(e.getStd().getId());
        model.setBatchId(e.getBatch().getId());
      //  model.setStd(e.getStd());
       // model.setBatch(e.getBatch());
        model.setBatchName(e.getBatchName());
        model.setJoinDate(e.getJoinDate());
        model.setFee(e.getFee());
        return model;
    }

   
    public Enrollment convertToEntity(EnrollmentModel model) {
        Enrollment e = new Enrollment();

        StudentDetails student = studentRepository.findById(model.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + model.getStudentId()));

        Batch batch = batchRepository.findById(model.getBatchId())
                .orElseThrow(() -> new RuntimeException("Batch not found with id: " + model.getBatchId()));

        e.setStd(student);
        e.setBatch(batch);
        e.setBatchName(batch.getName());
        e.setJoinDate(model.getJoinDate());
        e.setFee(model.getFee());

        return e;
    }
}
