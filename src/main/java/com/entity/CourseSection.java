package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 课程章节表
 */
@Data
public class CourseSection {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 课程id
     */
    private Integer courseId;
    /**
     * 章节标题
     */
    private String title;
    /**
     * 视频地址
     */
    private String videoUrl;
    /**
     * 视频时长
     */
    private Integer duration;
    /**
     * 排序
     */
    private Integer sortOrder;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

}
