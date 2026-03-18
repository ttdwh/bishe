package com.service.impl;

import com.entity.User;
import com.entity.TeacherInfo;
import com.mapper.LoginMapper;
import com.mapper.TeacherInfoMapper;
import com.service.AdminUserService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员用户管理服务实现
 */
@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private LoginMapper loginMapper;

    @Autowired
    private TeacherInfoMapper teacherInfoMapper;

    @Override
    public Result<?> getAllUsers(String keyword, String role, Integer page, Integer pageSize) {
        // 计算偏移量
        Integer offset = (page - 1) * pageSize;

        // 查询用户列表
        List<User> users = loginMapper.getAllUsers(keyword, role, offset, pageSize);

        // 查询总数
        Integer total = loginMapper.countAllUsers(keyword, role);

        // 构建返回数据
        List<Map<String, Object>> userList = new ArrayList<>();
        for (User user : users) {
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", user.getId());
            userMap.put("username", user.getUsername());
            userMap.put("realName", user.getRealName());
            userMap.put("phone", user.getPhone());
            userMap.put("email", user.getEmail());
            userMap.put("role", user.getRole());
            userMap.put("status", user.getStatus());
            userMap.put("createTime", user.getCreateTime());

            // 如果是教师，获取教师信息
            if ("teacher".equals(user.getRole())) {
                TeacherInfo teacherInfo = teacherInfoMapper.getByUserId(user.getId());
                if (teacherInfo != null) {
                    userMap.put("qualification", teacherInfo.getQualification());
                    userMap.put("auditStatus", teacherInfo.getAuditStatus());
                    userMap.put("auditRemark", teacherInfo.getAuditRemark());
                } else {
                    userMap.put("qualification", "");
                    userMap.put("auditStatus", 0);
                    userMap.put("auditRemark", "");
                }
            }

            userList.add(userMap);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("list", userList);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);

        return Result.success(result);
    }

    @Override
    public Result<?> getUserById(Integer userId) {
        User user = loginMapper.getUserById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        Map<String, Object> userMap = new HashMap<>();
        userMap.put("id", user.getId());
        userMap.put("username", user.getUsername());
        userMap.put("realName", user.getRealName());
        userMap.put("phone", user.getPhone());
        userMap.put("email", user.getEmail());
        userMap.put("role", user.getRole());
        userMap.put("status", user.getStatus());
        userMap.put("createTime", user.getCreateTime());

        // 如果是教师，获取教师信息
        if ("teacher".equals(user.getRole())) {
            TeacherInfo teacherInfo = teacherInfoMapper.getByUserId(user.getId());
            if (teacherInfo != null) {
                userMap.put("qualification", teacherInfo.getQualification());
                userMap.put("auditStatus", teacherInfo.getAuditStatus());
                userMap.put("auditRemark", teacherInfo.getAuditRemark());
                userMap.put("intro", teacherInfo.getIntro());
            }
        }

        return Result.success(userMap);
    }

    @Override
    @Transactional
    public Result<?> updateUserStatus(Integer userId, String status) {
        User user = loginMapper.getUserById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        loginMapper.updateUserStatus(userId, status);
        return Result.success("更新成功");
    }

    @Override
    @Transactional
    public Result<?> auditTeacher(Integer userId, Integer auditStatus, String auditRemark) {
        User user = loginMapper.getUserById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        if (!"teacher".equals(user.getRole())) {
            return Result.error("该用户不是教师");
        }

        TeacherInfo teacherInfo = teacherInfoMapper.getByUserId(userId);
        if (teacherInfo == null) {
            return Result.error("教师信息不存在");
        }

        teacherInfo.setAuditStatus(auditStatus);
        teacherInfo.setAuditRemark(auditRemark);
        teacherInfo.setUpdateTime(LocalDateTime.now());
        teacherInfoMapper.update(teacherInfo);

        return Result.success("审核成功");
    }

    @Override
    @Transactional
    public Result<?> deleteUser(Integer userId) {
        User user = loginMapper.getUserById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }

        // 如果是教师，先删除教师信息
        if ("teacher".equals(user.getRole())) {
            teacherInfoMapper.deleteByUserId(userId);
        }

        loginMapper.deleteUser(userId);
        return Result.success("删除成功");
    }

    @Override
    public Result<?> getUserStatistics() {
        // 统计总用户数
        Integer totalUsers = loginMapper.countAllUsers(null, null);

        // 统计教师数
        Integer totalTeachers = loginMapper.countAllUsers(null, "teacher");

        // 统计学生数
        Integer totalStudents = loginMapper.countAllUsers(null, "student");

        // 统计待审核教师数
        Integer pendingTeachers = teacherInfoMapper.countPendingTeachers();

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalUsers", totalUsers);
        statistics.put("totalTeachers", totalTeachers);
        statistics.put("totalStudents", totalStudents);
        statistics.put("pendingTeachers", pendingTeachers);

        return Result.success(statistics);
    }
}
