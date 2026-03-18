package com.service.impl;

import com.dto.LoginDTO;
import com.dto.RegisterDTO;
import com.entity.User;
import com.mapper.LoginMapper;
import com.service.LoginService;
import com.util.EmailCodeUtils;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
/**
 * 登录服务实现
 */
@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;
    @Autowired
    private EmailCodeUtils emailCodeUtils;
    /**
     * 用户登录
     * @param loginDTO 登录信息
     * @return 登录结果
     */
    @Override
    public Result<?> userlogin(LoginDTO loginDTO) {
         User user = loginMapper.selUser(loginDTO);
         if (user == null){
             return Result.fail("用户名或密码错误");
         }
        return Result.success("用户登录成功", user);
    }
    /**
     * 发送邮箱验证码
     * @param email 邮箱
     * @return 发送结果
     */
    @Override
    public Result<?> sendEmailCode(String email) {
        System.out.println("发送邮箱验证码");
        emailCodeUtils.sendEmailCode(email);
        return Result.success("发送成功");
    }
    /**
     * 注册账号
     * @param registerDTO 注册信息
     * @return 注册结果
     */
    @Override
    public Result<?> register(RegisterDTO registerDTO) {
        Boolean i =emailCodeUtils.verifyCode(registerDTO.getEmail(), registerDTO.getCode());
        if (i==false){
            return Result.fail("验证码错误");
        }
        User user = new User();
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        user.setUsername(registerDTO.getUsername());
        user.setPassword(registerDTO.getPassword());
        user.setRealName(registerDTO.getRealName());
        user.setPhone(registerDTO.getPhone());
        user.setEmail(registerDTO.getEmail());
        user.setRole(registerDTO.getRole());
        int j= loginMapper.register(user);
        if (j<=0){
            return Result.fail("注册失败");
        }
        return Result.success("注册成功");
    }
}
