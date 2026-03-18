package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 分类表
 */
@Data
public class address {
    /**
     * 分类id
     */
    private Integer id;
    /**
     * 分类名称
     */
    private Integer studentId;
    /**
     * 父级分类id
     */
    private String receiverName;
    /**
     * 分类排序
     */
    private String receiverPhone;
    /**
     * 创建时间
     */
    private String receiverAddress;
    /**
     * 创建时间
     */
    private Integer isDefault;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

}
