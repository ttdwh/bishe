package com.service;

import com.entity.Course;
import com.util.Result;

public interface CourseService {
    Result<?> getCourseList(Integer categoryId);

    Result<?> getCourseDetail(Integer courseId);
    
    Result<?> getTeacherCourses(Integer teacherId);
    
    Result<?> getStudentCourses(Integer studentId);
    
    Result<?> addCourse(Course course);
    
    Result<?> updateCourse(Course course);
    
    Result<?> updateCourseStatus(Integer courseId, Integer status);
    
    Result<?> deleteCourse(Integer courseId);
}
