package com.service;

import com.dto.LoginDTO;
import com.dto.RegisterDTO;
import com.util.Result;
/**
 * 登录服务
 */
public interface LoginService {
    /**
     * 用户登录
     */
    Result<?> userlogin(LoginDTO loginDTO);
    /**
     * 发送邮箱验证码
     */
    Result<?> sendEmailCode(String email);
    /**
     * 注册账号
     */
    Result<?> register(RegisterDTO registerDTO);

}
