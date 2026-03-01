package com.vo;

import com.entity.Course;
import com.entity.CourseMaterial;
import com.entity.CourseSection;
import lombok.Data;

import java.util.List;

@Data
public class CourseVO {
    private Course course;
    private List<CourseMaterial> courseMaterialList;
    private List<CourseSection> courseSectionList;
}
