package com.service;

import com.dto.LoginDTO;
import com.dto.RegisterDTO;
import com.util.Result;

public interface LoginService {
    Result<?> userlogin(LoginDTO loginDTO);

    Result<?> sendEmailCode(String email);

    Result<?> register(RegisterDTO registerDTO);

}
