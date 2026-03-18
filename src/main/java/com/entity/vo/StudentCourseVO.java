package com.entity.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StudentCourseVO {
    /**
     * 记录ID
     */
    private Integer id;
    
    /**
     * 学生ID
     */
    private Integer studentId;
    
    /**
     * 学生姓名
     */
    private String studentName;
    
    /**
     * 学生头像
     */
    private String studentAvatar;
    
    /**
     * 课程ID
     */
    private Integer courseId;
    
    /**
     * 课程标题
     */
    private String courseTitle;
    
    /**
     * 学习进度(0-100)
     */
    private Integer progress;
    
    /**
     * 最后学习时间
     */
    private LocalDateTime lastStudyTime;
    
    /**
     * 已完成章节数
     */
    private Integer completedCount;
    
    /**
     * 总章节数
     */
    private Integer totalCount;
}