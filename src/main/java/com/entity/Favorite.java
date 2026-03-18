package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 收藏表
 */
@Data
public class Favorite {
    /**
     * 收藏id
     */
    private Integer id;
    /**
     * 用户id
     */
    private Integer userId;
    /**
     * 收藏目标id
     */
    private Integer targetId;
    /**
     * 收藏目标类型
     */
    private String targetType;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
