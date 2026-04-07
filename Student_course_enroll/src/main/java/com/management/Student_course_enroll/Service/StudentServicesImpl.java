package com.management.Student_course_enroll.Service;
import com.management.Student_course_enroll.Entity.Student_entity;
import com.management.Student_course_enroll.Repository.Student_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import com.management.Student_course_enroll.Service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class StudentServicesImpl implements StudentService {
    @Autowired
    private Student_Repository repository;
    @Override
    public Student_entity create(Student_entity student) {
        Student_entity newStudent = new Student_entity();
        newStudent.setName(student.getName());
        newStudent.setCourse(student.getCourse());
        newStudent.setEmail(student.getEmail());
        newStudent.setPhone(student.getPhone());
        newStudent.setAddress(student.getAddress());
        repository.save(newStudent);
        return newStudent;
    }

    @Override
    public String update(long id, Student_entity student) {
        Student_entity oldStudent=repository.findById(id).orElse(null);
        if(oldStudent!=null){
            oldStudent.setName(student.getName());
            oldStudent.setCourse(student.getCourse());
            oldStudent.setEmail(student.getEmail());
            oldStudent.setPhone(student.getPhone());
            oldStudent.setAddress(student.getAddress());
            repository.save(oldStudent);


        }
        return "Update successful";
    }

    @Override
    public String delete(long id) {
        if(repository.existsById(id)){
            repository.deleteById(id);
        }
        return "Student Deleted Successfully";
    }

    @Override
    public Student_entity read(long id) {
        Student_entity stu=repository.findById(id).orElse(null);
        if(stu==null){
            return null;
        }
        Student_entity copyforead=new Student_entity();
        copyforead.setId(stu.getId());
        copyforead.setName(stu.getName());
        copyforead.setCourse(stu.getCourse());
        copyforead.setEmail(stu.getEmail());
        copyforead.setPhone(stu.getPhone());
        copyforead.setAddress(stu.getAddress());
        return copyforead;

    }

    @Override
    public List<Student_entity> readAll() {
        List<Student_entity> stu=repository.findAll();
        List<Student_entity> copy=new ArrayList<>();
        if(stu==null){
            return null;
        }
        for(Student_entity student:stu){
            Student_entity copyforead=new Student_entity();
            copyforead.setId(student.getId());
            copyforead.setName(student.getName());
            copyforead.setCourse(student.getCourse());
            copyforead.setEmail(student.getEmail());
            copyforead.setPhone(student.getPhone());
            copyforead.setAddress(student.getAddress());
                copy.add(copyforead);
        }
        return copy;
    }
}
