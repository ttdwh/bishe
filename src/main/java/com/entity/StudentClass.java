package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 学生课程表
 */
@Data
public class StudentClass {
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
    private Integer classId;
    /**
     * 加入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime joinedAt;
}
