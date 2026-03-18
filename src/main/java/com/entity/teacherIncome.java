package com.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 讲师收入表
 */
@Data
public class teacherIncome {
    /**
     * 主键
     */
    private Integer id;
    /**
     * 讲师id
     */
    private Integer teacherId;
    /**
     * 订单项id
     */
    private Integer orderItemId;
    /**
     * 金额
     */
    private Double amount;
    /**
     * 状态 0-待结算 1-已结算
     */
    private Integer status;
    /**
     * 结算时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime settleTime;
    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;
}
