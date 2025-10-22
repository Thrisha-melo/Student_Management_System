package com.example.Student_Management.Controller;


import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.TeacherModel;
import com.example.Student_Management.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;


    @GetMapping(value = "/GetTeacher", produces = "application/json")
    public ApiResponse<List<TeacherModel>> GetTeacher() {
        return teacherService.GetTeacher();
    }

    @PostMapping(value = "/TeacherList", produces = "application/json")
    public ApiResponse<TeacherModel> CreateTeacher(@RequestBody TeacherModel teacherModel) {
        return teacherService.CreateTeacher(teacherModel);
    }

    @GetMapping(value = "/TeacherId/{id}", produces = "application/json")
    public ApiResponse<Optional<TeacherModel>> GetByTeacherId(@PathVariable("id") int id) {
        return teacherService.GetByStudentId(id);
    }

    @PutMapping(value = "/TeacherDetails/{id}", produces = "application/json")
    public ApiResponse<TeacherModel> UpdateStudent(@RequestBody TeacherModel studentModel, @PathVariable("id") int id) {
        return teacherService.UpdateTeacher(studentModel, id);
    }

    @DeleteMapping(value = "/TeacherDelete/{id}", produces = "application/json")
    public ApiResponse<String> DeleteById(@PathVariable("id") int id) {
        return teacherService.DeleteById(id);
    }

    @GetMapping(value = "/TeacherCriteria", produces = "application/json")
    public ApiResponse<Optional<TeacherModel>> getTeacherByCertainCriteria(@RequestParam(name = "name") String name) {
        return teacherService.getTeacherCertainCriteria(name);
    }
}
