package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 商品表
 */
@Data
public class Product {
    /**
     * 商品ID
     */
    private Integer id;
    /**
     * 商品名称
     */
    private String name;
    /**
     * 商品描述
     */
    private String description;
    /**
     * 商品价格
     */
    private Double price;
    /**
     * 库存数量
     */
    private Integer stock;
    /**
     * 商品图片
     */
    private String imageUrl;
    /**
     * 讲师ID
     */
    private Integer teacherId;
    /**
     * 分类ID
     */
    private Integer categoryId;
    /**
     * 状态 0-下架 1-上架
     */
    private Integer status;
    /**
     * 销量
     */
    private Integer sales;
    /**
     * 课程ID，0表示通用商品
     */
    private Integer courseId;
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
