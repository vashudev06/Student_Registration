package com.management.Student_course_enroll.Response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.management.Student_course_enroll.Entity.Student_entity;
import lombok.Data;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class ApiResponse<T> {
    T response;
    private Integer status;
    private String message;
    private String salt;
    private boolean success;
    private String key;
}