package com.example.Student_Management.Service;

import com.example.Student_Management.Entity.StudentDetails;
import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.Students;
import com.example.Student_Management.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    StudentRepository studentrepository;
    StudentService studentservice;

    public ApiResponse<List<Students>> GetStudent() {
        List<StudentDetails> studentlist=studentrepository.findAll();
        List<Students> student=new ArrayList<>();
        for (StudentDetails std : studentlist) {
            student.add(convertToModel(std));
        }
        return ApiResponse.success(student);
    }

    public ApiResponse<Students> CreateStudent(Students studentmodel) {
        StudentDetails student=convertToEntity(studentmodel);
        StudentDetails saveStudent=studentrepository.save(student);
        return ApiResponse.success(convertToModel(saveStudent));
    }
    public ApiResponse<Optional<Students>> GetByStudentId(int id) {
        Optional<StudentDetails> optionalStd=studentrepository.findById(id);
        if(optionalStd.isPresent())
        {
            return ApiResponse.success(Optional.of(convertToModel(optionalStd.get())));

        }
        else {
            return ApiResponse.error("not found :"+id);
        }
    }

    public ApiResponse <Students> UpdateStudent(Students studentmodel,  int id) {
        Optional<StudentDetails> optionalStudent = studentrepository.findById(id);
        if (optionalStudent.isPresent()) {
            StudentDetails sc = optionalStudent.get();

            sc.setName(studentmodel.getName());
            sc.setAddress(studentmodel.getAddress());
            sc.setPhoneNo(studentmodel.getPhoneNo());
            StudentDetails s=studentrepository.save(sc);
            return ApiResponse.success(convertToModel(s));

        } else {

            return ApiResponse.error("NOT FOUND:"+id);
        }
    }

    public ApiResponse<String> DeleteById(int id) {
        if (studentrepository.existsById(id)) {
            studentrepository.deleteById(id);
            return  ApiResponse.success("deleted Successfully....");
        } else {
            return ApiResponse.error("Student not found with id " + id);
        }
    }
    public ApiResponse <Optional<Students>> getStudentByCertainCriteria(String name) {
        Optional<StudentDetails> optionalstudent = studentrepository.findByName(name);
        if (optionalstudent.isPresent()) {
            return  ApiResponse.success(Optional.of(convertToModel(optionalstudent.get())));
        }
        else {
            return ApiResponse.error("CANT FIND A STUDENT WITH NAME:" + name);
        }
    }
    public static Students convertToModel(StudentDetails user) {
        Students userModel = new Students();
        userModel.setName(user.getName());
        userModel.setAddress(user.getAddress());
        userModel.setPhoneNo(user.getPhoneNo());
        return userModel;
    }
    public static StudentDetails convertToEntity(Students userModel) {
        StudentDetails user = new StudentDetails();
        user.setName(userModel.getName());
        user.setAddress(userModel.getAddress());
        user.setPhoneNo(userModel.getPhoneNo());
        return user;
    }


}
