package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 课程表
 */
@Data
public class Course {
    /**
     * 课程id
     */
    private Integer id;
    /**
     * 课程标题
     */
    private String title;
    /**
     * 课程描述
     */
    private String description;
    /**
     * 课程图url
     */
    private String coverUrl;
    /**
     * 课程价格
     */
    private Double price;
    /**
     * 课程所属老师id
     */
    private Integer teacherId;
    /**
     * 课程所属分类id
     */
    private Integer categoryId;
    /**
     * 审核状态
     */
    private Integer auditStatus;
    /**
     * 课程状态
     */
    private Integer status;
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
