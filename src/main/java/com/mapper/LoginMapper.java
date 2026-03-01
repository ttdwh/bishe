package com.mapper;

import com.dto.LoginDTO;
import com.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LoginMapper {
    User selUser(LoginDTO loginDTO);

    int register(User user);

}

