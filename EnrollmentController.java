package com.example.Student_Management.Controller;

import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.EnrollmentModel;
import com.example.Student_Management.Service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @GetMapping(value = "/GetEnrollment", produces = "application/json")
    public ApiResponse<List<EnrollmentModel>> GetEnrollment() {
        return enrollmentService.getAll();
    }

    @PostMapping(value = "/EnrollmentList", produces = "application/json")
    public ApiResponse<EnrollmentModel> CreateEnrollment(@RequestBody EnrollmentModel model) {
        return enrollmentService.create(model);
    }

    @GetMapping(value = "/EnrollmentId/{id}", produces = "application/json")
    public ApiResponse<Optional<EnrollmentModel>> GetEnrollmentById(@PathVariable("id") int id) {
        return enrollmentService.getById(id);
    }

    @PutMapping(value = "/EnrollmentDetails/{id}", produces = "application/json")
    public ApiResponse<EnrollmentModel> UpdateEnrollment(@RequestBody EnrollmentModel model, @PathVariable("id") int id) {
        return enrollmentService.update(id, model);
    }

    @DeleteMapping(value = "/EnrollmentDelete/{id}", produces = "application/json")
    public ApiResponse<String> DeleteEnrollment(@PathVariable("id") int id) {
        return enrollmentService.delete(id);
    }

    @GetMapping(value = "/EnrollmentCriteria", produces = "application/json")
    public ApiResponse<Optional<EnrollmentModel>> GetEnrollmentByBatchName(@RequestParam(name = "name") String name) {
        return enrollmentService.searchByBatchName(name);
    }
}
