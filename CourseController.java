package com.example.Student_Management.Controller;

import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.CourseModel;
import com.example.Student_Management.Model.TeacherModel;
import com.example.Student_Management.Service.CourseService;
import com.example.Student_Management.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class CourseController {
    @Autowired
    private CourseService teacherService;


    @GetMapping(value = "/GetCourse", produces = "application/json")
    public ApiResponse<List<CourseModel>> GetCourse() {
        return teacherService.GetCourse();
    }

    @PostMapping(value = "/CourseList", produces = "application/json")
    public ApiResponse<CourseModel> CreateCourse(@RequestBody CourseModel teacherModel) {
        return teacherService.CreateCourse(teacherModel);
    }

    @GetMapping(value = "/CourseId/{id}", produces = "application/json")
    public ApiResponse<Optional<CourseModel>> GetByTeacherId(@PathVariable("id") int id) {
        return teacherService.GetByCourseId(id);
    }

    @PutMapping(value = "/CourseDetails/{id}", produces = "application/json")
    public ApiResponse<CourseModel> UpdateCourse(@RequestBody CourseModel courseModel, @PathVariable("id") int id) {
        return teacherService.UpdateCourse(courseModel, id);
    }

    @DeleteMapping(value = "/CourseDelete/{id}", produces = "application/json")
    public ApiResponse<String> DeleteById(@PathVariable("id") int id) {
        return teacherService.DeleteById(id);
    }

    @GetMapping(value = "/CourseCriteria", produces = "application/json")
    public ApiResponse<Optional<CourseModel>> getCourseByCertainCriteria(@RequestParam(name = "name") String name) {
        return teacherService.getCourseByCertainCriteria(name);
    }
}
