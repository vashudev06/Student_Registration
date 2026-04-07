package com.management.Student_course_enroll.Service;

import com.management.Student_course_enroll.Entity.Student_entity;

import java.util.List;

public interface StudentService {
    Student_entity create(Student_entity student);
    String update(long id,Student_entity student);
    String delete(long id);
    Student_entity read(long id);
    List<Student_entity> readAll();
}
