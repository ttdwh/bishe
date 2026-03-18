package com.controller;

import com.entity.Course;
import com.entity.User;
import com.mapper.CourseMapper;
import com.mapper.CourseSectionMapper;
import com.mapper.CourseMaterialMapper;
import com.mapper.LoginMapper;
import com.service.AdminCourseService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 管理员课程管理控制器
 */
@RestController
@RequestMapping("admin/course")
public class AdminCourseController {

    @Autowired
    private AdminCourseService adminCourseService;

    /**
     * 获取待审核课程列表
     */
    @GetMapping("getPendingCourses")
    public Result<?> getPendingCourses(@RequestParam(defaultValue = "1") Integer page,
                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        return adminCourseService.getPendingCourses(page, pageSize);
    }

    /**
     * 获取已审核课程列表
     */
    @GetMapping("getAuditedCourses")
    public Result<?> getAuditedCourses(@RequestParam(defaultValue = "1") Integer page,
                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        return adminCourseService.getAuditedCourses(page, pageSize);
    }

    /**
     * 获取课程详情
     */
    @GetMapping("getCourseDetail")
    public Result<?> getCourseDetail(@RequestParam Integer courseId) {
        return adminCourseService.getCourseDetail(courseId);
    }

    /**
     * 审核课程
     */
    @PostMapping("auditCourse")
    public Result<?> auditCourse(@RequestBody Map<String, Object> params) {
        Integer courseId = (Integer) params.get("courseId");
        Integer auditStatus = (Integer) params.get("auditStatus");
        String auditRemark = (String) params.get("auditRemark");
        
        if (courseId == null || auditStatus == null) {
            return Result.error("参数不能为空");
        }
        
        return adminCourseService.auditCourse(courseId, auditStatus, auditRemark);
    }

    /**
     * 删除课程
     */
    @PostMapping("deleteCourse")
    public Result<?> deleteCourse(@RequestBody Map<String, Object> params) {
        Integer courseId = (Integer) params.get("courseId");
        if (courseId == null) {
            return Result.error("课程ID不能为空");
        }
        return adminCourseService.deleteCourse(courseId);
    }

    /**
     * 获取课程统计信息
     */
    @GetMapping("getCourseStatistics")
    public Result<?> getCourseStatistics() {
        return adminCourseService.getCourseStatistics();
    }
}
