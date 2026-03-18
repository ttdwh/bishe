package com.entity.vo;

import com.entity.Submission;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 作业详情VO（包含提交信息）
 */
@Data
public class AssignmentDetailVO {
    /**
     * 作业id
     */
    private Integer id;
    /**
     * 班级id
     */
    private Integer classId;
    /**
     * 作业标题
     */
    private String title;
    /**
     * 作业内容
     */
    private String content;
    /**
     * 截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime deadline;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    /**
     * 是否已提交
     */
    private Boolean isSubmitted;
    /**
     * 提交信息
     */
    private Submission submission;
}
