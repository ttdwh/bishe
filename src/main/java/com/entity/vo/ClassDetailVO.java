package com.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 班级详情VO
 */
@Data
public class ClassDetailVO {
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
     * 课程标题
     */
    private String courseTitle;
    /**
     * 课程封面
     */
    private String courseCoverUrl;
    /**
     * 教师id
     */
    private Integer teacherId;
    /**
     * 教师名称
     */
    private String teacherName;
    /**
     * 班级描述
     */
    private String description;
    /**
     * 学习进度
     */
    private Integer progress;
    /**
     * 最后学习章节ID
     */
    private Integer lastSectionId;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
