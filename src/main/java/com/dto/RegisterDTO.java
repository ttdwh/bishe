package com.dto;

import lombok.Data;
/**
 * 注册DTO
 */
@Data
public class RegisterDTO {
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

    private String code;
}
