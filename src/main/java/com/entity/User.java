package com.entity;

import cn.hutool.core.date.DateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
/**
 * 用户表
 */
@Data
public class User implements Serializable {
    /**
     *用户Id
     */
    private Integer id;
    /**
     *用户名
     */
    private String username;
    /**
     *密码
     */
    private String password;
    /**
     *昵称
     */
    private String realName;
    /**
     *手机
     */
    private String phone;
    /**
     *邮箱
     */
    private String email;
    /**
     *用户类型
     */
    private String role;
    /**
     *状态
     */
    private String status;
    /**
     *创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /**
     *更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
