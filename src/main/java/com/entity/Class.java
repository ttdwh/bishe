package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 班级表
 */
@Data
public class Class {
    /**
     * 班级id
     */
    private Integer id;
    /**
     * 班级名称
     */
    private String name;
    /**
     * 课程id
     */
    private Integer courseId;
    /**
     * 教师id
     */
    private Integer teacherId;
    /**
     * 班级描述
     */
    private String description;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
