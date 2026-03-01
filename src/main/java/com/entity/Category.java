package com.entity;

import lombok.Data;

import java.time.LocalDateTime;
/**
 * 分类表
 */
@Data
public class Category {
    /**
     * 分类id
     */
    private Integer id;
    /**
     * 分类名称
     */
    private String name;
    /**
     * 父级分类id
     */
    private Integer parentId;
    /**
     * 分类排序
     */
    private Integer sortOrder;
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
}
