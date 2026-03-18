package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Submission {
    private Integer id;
    private Integer assignmentId;
    private Integer studentId;
    private String content;
    private String imageUrls;
    private LocalDateTime submitTime;
    private Integer status;
    private Integer score;
    private String comment;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updatedAt;
    
    private String studentName;
    private String studentAvatar;
    private String studentUsername;
}
