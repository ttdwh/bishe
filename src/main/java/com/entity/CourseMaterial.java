package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 课程资料表
 */
@Data
public class CourseMaterial {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 课程id
     */
    private Integer courseId;
    /**
     * 文件名
     */
    private String name;
    /**
     * 文件路径
     */
    private String fileUrl;
    /**
     * 文件类型
     */
    private String type;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
