package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 订单表
 */
@Data
public class Order {
    /**
     * 订单id
     */
    private Integer id;
    /**
     * 订单编号
     */
    private String orderNo;
    /**
     * 学生id
     */
    private Integer studentId;
    /**
     * 订单总金额
     */
    private Double totalAmount;
    /**
     * 订单状态
     */
    private Integer payStatus;
    
    /**
     * 订单状态（字符串）
     */
    private String status;
    /**
     * 支付方式
     */
    private String payMethod;
    /**
     * 支付时间
     */
    private LocalDateTime payTime;
    /**
     * 收货人信息
     */
    private String receiverName;
    /**
     * 收货人手机号
     */
    private String receiverPhone;
    /**
     * 收货人地址
     */
    private String receiverAddress;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createAt;
    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateAt;
}
