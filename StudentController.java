package com.example.Student_Management.Controller;

import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.Students;
import com.example.Student_Management.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class StudentController {
    @Autowired
    private StudentService studentService;


    @GetMapping(value = "/GetStudent", produces = "application/json")
    public ApiResponse<List<Students>> GetStudent() {
        return studentService.GetStudent();
    }

    @PostMapping(value = "/StudentList", produces = "application/json")
    public ApiResponse<Students> CreateStudent(@RequestBody Students studentModel) {
        return studentService.CreateStudent(studentModel);
    }

    @GetMapping(value = "/StudentId/{id}", produces = "application/json")
    public ApiResponse<Optional<Students>> GetByStudentId(@PathVariable("id") int id) {
        return studentService.GetByStudentId(id);
    }

    @PutMapping(value = "/StudentDetails/{id}", produces = "application/json")
    public ApiResponse<Students> UpdateStudent(@RequestBody Students studentModel, @PathVariable("id") int id) {
        return studentService.UpdateStudent(studentModel, id);
    }

    @DeleteMapping(value = "/StudentDelete/{id}", produces = "application/json")
    public ApiResponse<String> DeleteById(@PathVariable("id") int id) {
        return studentService.DeleteById(id);
    }

    @GetMapping(value = "/StudentCriteria", produces = "application/json")
    public ApiResponse<Optional<Students>> getStudentByCertainCriteria(@RequestParam(name = "name") String name) {
        return studentService.getStudentByCertainCriteria(name);
    }

}
