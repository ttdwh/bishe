package com.controller;

import com.dto.LoginDTO;
import com.dto.RegisterDTO;
import com.service.LoginService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * 登录控制器
 */
@RestController
@RequestMapping("Login")
public class LogController {
    @Autowired
    private LoginService loginService;
    /**
     * 用户登录
     */
    @PostMapping("Login")
    public Result<?> userlogin(@RequestBody LoginDTO loginDTO){
        if (loginDTO.getUsername() == null){
            return Result.paramError("用户名不能为空");
        }
        if (loginDTO.getPassword() == null){
            return Result.paramError("密码不能为空");
        }
        System.out.println("成功");
        return loginService.userlogin(loginDTO);
    }
    /**
     * 发送邮箱验证码
     */
    @PostMapping("SendMail")
    public Result<?> sendMail(@RequestBody String email){
        if (email == null){
            return Result.paramError("邮箱不能为空");
        }
        return loginService.sendEmailCode(email);
    }
    /**
     * 注册账号
     */
    @PostMapping("Register")
    public Result<?> register(@RequestBody RegisterDTO registerDTO){
        if (registerDTO.getUsername() == null){
            return Result.paramError("用户名不能为空");
        }
        if (registerDTO.getPassword() == null){
            return Result.paramError("密码不能为空");
        }
        if (registerDTO.getEmail() == null){
            return Result.paramError("邮箱不能为空");
        }
        if (registerDTO.getCode() == null){
            return Result.paramError("验证码不能为空");
        }
        return loginService.register(registerDTO);
    }
}
