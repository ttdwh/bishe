package com.controller;

import com.entity.User;
import com.entity.TeacherInfo;
import com.service.AdminUserService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 管理员用户管理控制器
 */
@RestController
@RequestMapping("admin/user")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    /**
     * 获取所有用户列表（教师和学生合并）
     */
    @GetMapping("getAllUsers")
    public Result<?> getAllUsers(@RequestParam(required = false) String keyword,
                                  @RequestParam(required = false) String role,
                                  @RequestParam(defaultValue = "1") Integer page,
                                  @RequestParam(defaultValue = "10") Integer pageSize) {
        return adminUserService.getAllUsers(keyword, role, page, pageSize);
    }

    /**
     * 根据ID获取用户详情
     */
    @GetMapping("getUserById")
    public Result<?> getUserById(@RequestParam Integer userId) {
        return adminUserService.getUserById(userId);
    }

    /**
     * 更新用户状态（启用/禁用）
     */
    @PostMapping("updateUserStatus")
    public Result<?> updateUserStatus(@RequestBody Map<String, Object> params) {
        Integer userId = (Integer) params.get("userId");
        String status = (String) params.get("status");
        if (userId == null || status == null) {
            return Result.error("参数不能为空");
        }
        return adminUserService.updateUserStatus(userId, status);
    }

    /**
     * 审核教师
     */
    @PostMapping("auditTeacher")
    public Result<?> auditTeacher(@RequestBody Map<String, Object> params) {
        Integer userId = (Integer) params.get("userId");
        Integer auditStatus = (Integer) params.get("auditStatus");
        String auditRemark = (String) params.get("auditRemark");
        if (userId == null || auditStatus == null) {
            return Result.error("参数不能为空");
        }
        return adminUserService.auditTeacher(userId, auditStatus, auditRemark);
    }

    /**
     * 删除用户
     */
    @PostMapping("deleteUser")
    public Result<?> deleteUser(@RequestBody Map<String, Object> params) {
        Integer userId = (Integer) params.get("userId");
        if (userId == null) {
            return Result.error("用户ID不能为空");
        }
        return adminUserService.deleteUser(userId);
    }

    /**
     * 获取用户统计信息
     */
    @GetMapping("getUserStatistics")
    public Result<?> getUserStatistics() {
        return adminUserService.getUserStatistics();
    }
}
