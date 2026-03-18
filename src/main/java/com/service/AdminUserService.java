package com.service;

import com.util.Result;

/**
 * 管理员用户管理服务
 */
public interface AdminUserService {

    /**
     * 获取所有用户列表（教师和学生合并）
     * @param keyword 搜索关键词（真实姓名、用户名、手机号）
     * @param role 用户角色（teacher/student）
     * @param page 页码
     * @param pageSize 每页大小
     * @return 用户列表
     */
    Result<?> getAllUsers(String keyword, String role, Integer page, Integer pageSize);

    /**
     * 根据ID获取用户详情
     * @param userId 用户ID
     * @return 用户详情
     */
    Result<?> getUserById(Integer userId);

    /**
     * 更新用户状态
     * @param userId 用户ID
     * @param status 状态（active/disabled）
     * @return 更新结果
     */
    Result<?> updateUserStatus(Integer userId, String status);

    /**
     * 审核教师
     * @param userId 用户ID
     * @param auditStatus 审核状态（0-待审核，1-已通过，2-已拒绝）
     * @param auditRemark 审核备注
     * @return 审核结果
     */
    Result<?> auditTeacher(Integer userId, Integer auditStatus, String auditRemark);

    /**
     * 删除用户
     * @param userId 用户ID
     * @return 删除结果
     */
    Result<?> deleteUser(Integer userId);

    /**
     * 获取用户统计信息
     * @return 统计信息
     */
    Result<?> getUserStatistics();
}
