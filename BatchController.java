package com.example.Student_Management.Controller;


import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.BatchModel;
import com.example.Student_Management.Service.BatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class BatchController {
    @Autowired
    private BatchService teacherService;


    @GetMapping(value = "/GetBatch", produces = "application/json")
    public ApiResponse<List<BatchModel>> GetBatch() {
        return teacherService.GetBatch();
    }

    @PostMapping(value = "/BatchList", produces = "application/json")
    public ApiResponse<BatchModel> CreateCourse(@RequestBody BatchModel teacherModel) {
        return teacherService.CreateBatch(teacherModel);
    }

    @GetMapping(value = "/BatchId/{id}", produces = "application/json")
    public ApiResponse<Optional<BatchModel>> GetByTeacherId(@PathVariable("id") int id) {
        return teacherService.GetByBatchId(id);
    }

    @PutMapping(value = "/BatchDetails/{id}", produces = "application/json")
    public ApiResponse<BatchModel> UpdateBatch(@RequestBody BatchModel courseModel, @PathVariable("id") int id) {
        return teacherService.UpdateBatch(courseModel, id);
    }

    @DeleteMapping(value = "/BatchDelete/{id}", produces = "application/json")
    public ApiResponse<String> DeleteById(@PathVariable("id") int id) {
        return teacherService.DeleteById(id);
    }

    @GetMapping(value = "/BatchCriteria", produces = "application/json")
    public ApiResponse<Optional<BatchModel>> getCourseByCertainCriteria(@RequestParam(name = "name") String name) {
        return teacherService.getBatchByCertainCriteria(name);
    }
}
