package com.service;

import com.util.Result;

/**
 * 管理员课程管理服务
 */
public interface AdminCourseService {

    /**
     * 获取待审核课程列表
     * @param page 页码
     * @param pageSize 每页大小
     * @return 待审核课程列表
     */
    Result<?> getPendingCourses(Integer page, Integer pageSize);

    /**
     * 获取已审核课程列表
     * @param page 页码
     * @param pageSize 每页大小
     * @return 已审核课程列表
     */
    Result<?> getAuditedCourses(Integer page, Integer pageSize);

    /**
     * 获取课程详情
     * @param courseId 课程ID
     * @return 课程详情
     */
    Result<?> getCourseDetail(Integer courseId);

    /**
     * 审核课程
     * @param courseId 课程ID
     * @param auditStatus 审核状态（1-已通过，2-已拒绝）
     * @param auditRemark 审核备注
     * @return 审核结果
     */
    Result<?> auditCourse(Integer courseId, Integer auditStatus, String auditRemark);

    /**
     * 删除课程
     * @param courseId 课程ID
     * @return 删除结果
     */
    Result<?> deleteCourse(Integer courseId);

    /**
     * 获取课程统计信息
     * @return 统计信息
     */
    Result<?> getCourseStatistics();
}
