package com.management.Student_course_enroll.Repository;

import com.management.Student_course_enroll.Entity.Student_entity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Student_Repository extends JpaRepository<Student_entity, Long> {
}
