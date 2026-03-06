package com.entity;

import lombok.Data;
/**
 * 学生课程表
 */
@Data
public class StudentCourse {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 学生id
     */
    private Integer studentId;
    /**
     * 课程id
     */
    private Integer courseId;
}
