package com.k24.bai4.service;


import org.springframework.stereotype.Service;

@Service
public class CourseService {

    public String getCourseById(String id) {
        // Giả lập không tìm thấy
        throw new ReflectiveOperationException("Course " + id + " not found");
    }
}
