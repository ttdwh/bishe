package com.vo;

import com.entity.Product;
import lombok.Data;

@Data
public class ProductVO {
    private Product product;
    private String teacherName;
    private String categoryName;
    private Integer courseId;
    private String courseName;
}
