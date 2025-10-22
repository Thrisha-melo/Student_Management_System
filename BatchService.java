package com.example.Student_Management.Service;

import com.example.Student_Management.Entity.Batch;
import com.example.Student_Management.Entity.Course;
import com.example.Student_Management.Exception.ApiResponse;
import com.example.Student_Management.Model.BatchModel;
import com.example.Student_Management.Repository.BatchRepository;
import com.example.Student_Management.Repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BatchService {
    @Autowired
    BatchRepository courseRepository;
    @Autowired
    private CourseRepository c;
    BatchService courseService;

    public ApiResponse<List<BatchModel>> GetBatch() {
        List<Batch> studentlist=courseRepository.findAll();
        List<BatchModel> student=new ArrayList<>();
        for (Batch std : studentlist) {
            student.add(convertToModel(std));
        }
        return ApiResponse.success(student);
    }

//    public ApiResponse<BatchModel> CreateBatch(BatchModel coursemodel) {
//        Batch student=convertToEntity(coursemodel);
//        Batch saveStudent=courseRepository.save(student);
//        return ApiResponse.success(convertToModel(saveStudent));
//    }
public ApiResponse<BatchModel> CreateBatch(BatchModel model) {

    Course course = c.findById(model.getCourseId())
            .orElseThrow(() -> new RuntimeException("Course not found with ID: " + model.getCourseId()));


    Batch batch = new Batch();
    batch.setName(model.getName());
    batch.setStartDate(model.getStartDate());
    batch.setCourse(course);


   Batch sb= courseRepository.save(batch);

    return ApiResponse.success(convertToModel(sb));


}
    public ApiResponse<Optional<BatchModel>> GetByBatchId(int id) {
        Optional<Batch> optionalStd=courseRepository.findById(id);
        if(optionalStd.isPresent())
        {
            return ApiResponse.success(Optional.of(convertToModel(optionalStd.get())));

        }
        else {
            return ApiResponse.error("not found :"+id);
        }
    }

    public ApiResponse <BatchModel> UpdateBatch(BatchModel coursemodel,  int id) {
        Optional<Batch> optionalStudent = courseRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Batch sc = optionalStudent.get();

            sc.setName(coursemodel.getName());
            sc.setCourseId(coursemodel.getCourseId());
            sc.setStartDate(coursemodel.getStartDate());
            Batch s=courseRepository.save(sc);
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
    public ApiResponse<Optional<BatchModel>> getBatchByCertainCriteria(String name) {
        Optional<Batch> optionalCourse = courseRepository.findByName(name);
        if (optionalCourse.isPresent()) {
            return  ApiResponse.success(Optional.of(convertToModel(optionalCourse.get())));
        } else {
            return ApiResponse.error("CANT FIND A COURSE WITH NAME: " + name);
        }
    }


    public static BatchModel convertToModel(Batch user) {
        BatchModel userModel = new BatchModel();
        userModel.setName(user.getName());
        userModel.setStartDate(user.getStartDate());


        if (user.getCourse() != null) {
            userModel.setCourseId(user.getCourse().getId());
        }

        return userModel;
    }
    public static Batch convertToEntity(BatchModel userModel) {
        Batch user = new Batch();
        user.setName(userModel.getName());
        user.setCourseId(userModel.getCourseId());
        user.setStartDate(userModel.getStartDate());
        return user;
    }
}
