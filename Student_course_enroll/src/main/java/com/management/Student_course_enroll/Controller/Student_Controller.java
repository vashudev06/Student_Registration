package com.management.Student_course_enroll.Controller;

import com.management.Student_course_enroll.Entity.Student_entity;
import com.management.Student_course_enroll.Response.ApiResponse;
import com.management.Student_course_enroll.Response.ResponseBuilder;
import com.management.Student_course_enroll.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class Student_Controller {
    @Autowired
    private StudentService studentService;
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Student_entity>>   create(@RequestBody Student_entity student) {
        try{
            Student_entity createdStudent = studentService.create(student);
            ApiResponse<Student_entity> response = ResponseBuilder.buildResponse(student,200 ,"Entity Created",true);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ResponseBuilder.buildResponse(student,500 ,"Error",true)
            );
        }
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse<Student_entity>> get(@PathVariable long id) {
        try{
            Student_entity stu=studentService.read(id);
            if(stu == null){
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                            ResponseBuilder.buildResponse(null,404 ,"Entity Not Found",true)
                    );
            }
                ApiResponse<Student_entity> response = ResponseBuilder.buildResponse(stu,200 ,"Entity Found",true);
                return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ResponseBuilder.buildResponse(null,500 ,"Error",true)
            );
        }
    }
    @GetMapping("/getall")
    public ResponseEntity<ApiResponse<List<Student_entity>>> getAll() {
        try {
            List<Student_entity> stulist = studentService.readAll();
            ApiResponse<List<Student_entity>> response = ResponseBuilder.buildResponse(stulist, 200, "Entity Found", true);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ResponseBuilder.buildResponse(null,500 ,"Error",true)
            );
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable long id) {
        try{
            String result = studentService.delete(id);
            boolean success=!result.equals("Entity not found");
            int status=success? 200:400;
            return ResponseEntity.status(status).body(
                    ResponseBuilder.buildResponse(null,200 ,"Entity Deleted",true)

            );
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ResponseBuilder.buildResponse(null,500 ,"Error",true)
            );
        }

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<String>>  update(@PathVariable long id,@RequestBody Student_entity student) {
        try{
            String result = studentService.update(id, student);
            boolean success=!result.equals("Entity not found");
            int status=success? 200:400;
            return ResponseEntity.status(status).body(
                    ResponseBuilder.buildResponse(null,200 ,"Entity Updated",true)
            );
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                    ResponseBuilder.buildResponse(null,500 ,"Error",true)
            );

        }
    }
}
