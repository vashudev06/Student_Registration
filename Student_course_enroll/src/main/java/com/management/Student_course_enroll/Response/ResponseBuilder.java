package com.management.Student_course_enroll.Response;

public class ResponseBuilder {
    public static <T> ApiResponse<T> buildResponse(T data ,int status,String message,boolean success) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setResponse(data);
        response.setStatus(status);
        response.setMessage(message);
        response.setSuccess(status == 200);
        return response;

    }
}
