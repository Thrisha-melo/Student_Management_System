package com.example.Student_Management.Service;


import com.example.Student_Management.Entity.Teacher;
import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.TeacherModel;
import com.example.Student_Management.Repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {
    @Autowired
    TeacherRepository teacherRepository;
    TeacherService teacherService;

    public ApiResponse<List<TeacherModel>> GetTeacher() {
        List<Teacher> teacherlist=teacherRepository.findAll();
        List<TeacherModel> student=new ArrayList<>();
        for (Teacher std : teacherlist) {
            student.add(convertToModel(std));
        }
        return ApiResponse.success(student);
    }

    public ApiResponse<TeacherModel> CreateTeacher(TeacherModel teachermodel) {
        Teacher teacher=convertToEntity(teachermodel);
        Teacher saveteacher =teacherRepository.save(teacher);
        return ApiResponse.success(convertToModel(saveteacher));
    }
    public ApiResponse<Optional<TeacherModel>> GetByStudentId(int id) {
        Optional<Teacher> optionalStd=teacherRepository.findById(id);
        if(optionalStd.isPresent())
        {
            return ApiResponse.success(Optional.of(convertToModel(optionalStd.get())));

        }
        else {
            return ApiResponse.error("not found :"+id);
        }
    }

    public ApiResponse <TeacherModel> UpdateTeacher(TeacherModel teachermodel,  int id) {
        Optional<Teacher> optionalStudent = teacherRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Teacher sc = optionalStudent.get();

            sc.setName(teachermodel.getName());
            sc.setAddress(teachermodel.getAddress());
            sc.setPhoneNo(teachermodel.getPhoneNo());
            Teacher s=teacherRepository.save(sc);
            return ApiResponse.success(convertToModel(s));

        } else {

            return ApiResponse.error("NOT FOUND:"+id);
        }
    }

    public ApiResponse<String> DeleteById(int id) {
        if (teacherRepository.existsById(id)) {
            teacherRepository.deleteById(id);
            return  ApiResponse.success("deleted Successfully....");
        } else {
            return ApiResponse.error("Student not found with id " + id);
        }
    }
    public ApiResponse <Optional<TeacherModel>> getTeacherCertainCriteria(String name) {
        Optional<Teacher> optionalstudent = teacherRepository.findByName(name);
        if (optionalstudent.isPresent()) {
            return  ApiResponse.success(Optional.of(convertToModel(optionalstudent.get())));
        }
        else {
            return ApiResponse.error("CANT FIND A STUDENT WITH NAME:" + name);
        }
    }
    public static TeacherModel convertToModel(Teacher user) {
        TeacherModel userModel = new TeacherModel();
        userModel.setName(user.getName());
        userModel.setAddress(user.getAddress());
        userModel.setPhoneNo(user.getPhoneNo());
        return userModel;
    }
    public static Teacher convertToEntity(TeacherModel userModel) {
        Teacher user = new Teacher();
        user.setName(userModel.getName());
        user.setAddress(userModel.getAddress());
        user.setPhoneNo(userModel.getPhoneNo());
        return user;
    }
}
