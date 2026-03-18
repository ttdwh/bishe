package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 学习记录表
 */
@Data
public class LearningRecord {
    /**
     * 学习记录id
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
    /**
     * 章节id
     */
    private Integer sectionId;
    /**
     * 进度
     */
    private Integer progress;
    /**
     * 最后观看时间
     */
    private LocalDateTime lastWatchTime;
    /**
     * 是否完成
     */
    private Integer completed;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
}
