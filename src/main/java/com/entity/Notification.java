package com.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 通知表
 */
@Data
public class Notification {
    /**
     * 通知id
     */
    private Integer id;
    /**
     * 用户id
     */
    private Integer userId;
    /**
     * 通知类型
     */
    private String type;
    /**
     * 通知内容
     */
    private String content;
    /**
     * 是否已读
     */
    private Integer isRead;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
