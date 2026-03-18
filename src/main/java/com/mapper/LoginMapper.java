package com.mapper;

import com.dto.LoginDTO;
import com.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LoginMapper {
    User selUser(LoginDTO loginDTO);

    int register(User user);

    /**
     * 根据ID获取用户
     */
    @Select("SELECT * FROM user WHERE id = #{userId}")
    User getUserById(Integer userId);

    /**
     * 获取所有用户列表（支持搜索和筛选）
     */
    @Select("<script>" +
            "SELECT * FROM user " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (real_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR username LIKE CONCAT('%', #{keyword}, '%') " +
            "OR phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='role != null and role != \"\"'>" +
            "AND role = #{role} " +
            "</if>" +
            "</where>" +
            "ORDER BY create_time DESC " +
            "LIMIT #{offset}, #{pageSize}" +
            "</script>")
    List<User> getAllUsers(@Param("keyword") String keyword, @Param("role") String role,
                           @Param("offset") Integer offset, @Param("pageSize") Integer pageSize);

    /**
     * 统计用户数量（支持搜索和筛选）
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM user " +
            "<where>" +
            "<if test='keyword != null and keyword != \"\"'>" +
            "AND (real_name LIKE CONCAT('%', #{keyword}, '%') " +
            "OR username LIKE CONCAT('%', #{keyword}, '%') " +
            "OR phone LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='role != null and role != \"\"'>" +
            "AND role = #{role} " +
            "</if>" +
            "</where>" +
            "</script>")
    Integer countAllUsers(@Param("keyword") String keyword, @Param("role") String role);

    /**
     * 更新用户状态
     */
    @Update("UPDATE user SET status = #{status}, update_time = NOW() WHERE id = #{userId}")
    int updateUserStatus(@Param("userId") Integer userId, @Param("status") String status);

    /**
     * 删除用户
     */
    @Delete("DELETE FROM user WHERE id = #{userId}")
    int deleteUser(Integer userId);
}
