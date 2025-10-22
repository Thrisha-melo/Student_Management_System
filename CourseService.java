package com.example.Student_Management.Service;

import com.example.Student_Management.Entity.Course;
import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.CourseModel;
import com.example.Student_Management.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    CourseRepository courseRepository;
    CourseService courseService;

    public ApiResponse<List<CourseModel>> GetCourse() {
        List<Course> studentlist=courseRepository.findAll();
        List<CourseModel> student=new ArrayList<>();
        for (Course std : studentlist) {
            student.add(convertToModel(std));
        }
        return ApiResponse.success(student);
    }

    public ApiResponse<CourseModel> CreateCourse(CourseModel coursemodel) {
        Course student=convertToEntity(coursemodel);
        Course saveStudent=courseRepository.save(student);
        return ApiResponse.success(convertToModel(saveStudent));
    }
    public ApiResponse<Optional<CourseModel>> GetByCourseId(int id) {
        Optional<Course> optionalStd=courseRepository.findById(id);
        if(optionalStd.isPresent())
        {
            return ApiResponse.success(Optional.of(convertToModel(optionalStd.get())));

        }
        else {
            return ApiResponse.error("not found :"+id);
        }
    }

    public ApiResponse <CourseModel> UpdateCourse(CourseModel coursemodel,  int id) {
        Optional<Course> optionalStudent = courseRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Course sc = optionalStudent.get();

            sc.setName(coursemodel.getName());
            sc.setSyllabus(coursemodel.getSyllabus());
            sc.setDuration(coursemodel.getDuration());
            Course s=courseRepository.save(sc);
            return ApiResponse.success(convertToModel(s));

        } else {

            return ApiResponse.error("NOT FOUND:"+id);
        }
    }

    public ApiResponse<String> DeleteById(int id) {
        if (courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
            return  ApiResponse.success("deleted Successfully....");
        } else {
            return ApiResponse.error("Student not found with id " + id);
        }
    }
    public ApiResponse<Optional<CourseModel>> getCourseByCertainCriteria(String name) {
        Optional<Course> optionalCourse = courseRepository.findByName(name);
        if (optionalCourse.isPresent()) {
            return  ApiResponse.success(Optional.of(convertToModel(optionalCourse.get())));
        } else {
            return ApiResponse.error("CANT FIND A COURSE WITH NAME: " + name);
        }
    }


    public static CourseModel convertToModel(Course user) {
        CourseModel userModel = new CourseModel();
        userModel.setName(user.getName());
        userModel.setSyllabus(user.getSyllabus());
        userModel.setDuration(user.getDuration());
        return userModel;
    }
    public static Course convertToEntity(CourseModel userModel) {
        Course user = new Course();
        user.setName(userModel.getName());
        user.setSyllabus(userModel.getSyllabus());
        user.setDuration(userModel.getDuration());
        return user;
    }
}
