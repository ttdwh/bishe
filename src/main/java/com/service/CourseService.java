package com.service;

import com.util.Result;

public interface CourseService {
    Result<?> getCourseList(Integer categoryId);

    Result<?> getCourseDetail(Integer courseId);
}
