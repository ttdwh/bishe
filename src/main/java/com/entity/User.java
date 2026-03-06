package com.entity;

import cn.hutool.core.date.DateTime;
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
    private LocalDateTime createTime;
    /**
     *更新时间
     */
    private LocalDateTime updateTime;
}
