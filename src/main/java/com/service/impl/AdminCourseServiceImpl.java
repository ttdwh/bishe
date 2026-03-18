package com.service.impl;

import com.entity.Course;
import com.entity.User;
import com.mapper.CourseMapper;
import com.mapper.CourseSectionMapper;
import com.mapper.CourseMaterialMapper;
import com.mapper.LoginMapper;
import com.service.AdminCourseService;
import com.util.Result;
import com.vo.CourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员课程管理服务实现
 */
@Service
public class AdminCourseServiceImpl implements AdminCourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private CourseSectionMapper courseSectionMapper;

    @Autowired
    private CourseMaterialMapper courseMaterialMapper;

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public Result<?> getPendingCourses(Integer page, Integer pageSize) {
        // 计算偏移量
        Integer offset = (page - 1) * pageSize;

        // 查询待审核课程
        List<Course> courses = courseMapper.getCoursesByAuditStatus(0, offset, pageSize);

        // 查询总数
        Integer total = courseMapper.countCoursesByAuditStatus(0);

        // 构建返回数据
        List<Map<String, Object>> courseList = new ArrayList<>();
        for (Course course : courses) {
            Map<String, Object> courseMap = this.buildCourseMap(course);
            courseList.add(courseMap);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("list", courseList);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);

        return Result.success(result);
    }

    @Override
    public Result<?> getAuditedCourses(Integer page, Integer pageSize) {
        // 计算偏移量
        Integer offset = (page - 1) * pageSize;

        // 查询已审核课程
        List<Course> courses = courseMapper.getCoursesByAuditStatusNotZero(offset, pageSize);

        // 查询总数
        Integer total = courseMapper.countCoursesByAuditStatusNotZero();

        // 构建返回数据
        List<Map<String, Object>> courseList = new ArrayList<>();
        for (Course course : courses) {
            Map<String, Object> courseMap = this.buildCourseMap(course);
            courseList.add(courseMap);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("list", courseList);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);

        return Result.success(result);
    }

    @Override
    public Result<?> getCourseDetail(Integer courseId) {
        List<CourseVO> courseVOs = courseMapper.selectCourseDetail(courseId);
        if (courseVOs == null || courseVOs.isEmpty()) {
            return Result.error("课程不存在");
        }

        CourseVO courseVO = courseVOs.get(0);
        Course course = courseVO.getCourse();

        Map<String, Object> courseMap = this.buildCourseMap(course);

        // 添加课程章节和资料数量
        int sectionCount = courseSectionMapper.countByCourseId(courseId);
        int materialCount = courseMaterialMapper.countByCourseId(courseId);

        courseMap.put("sectionCount", sectionCount);
        courseMap.put("materialCount", materialCount);

        return Result.success(courseMap);
    }

    @Override
    @Transactional
    public Result<?> auditCourse(Integer courseId, Integer auditStatus, String auditRemark) {
        Course course = courseMapper.getCourseById(courseId);
        if (course == null) {
            return Result.error("课程不存在");
        }

        if (course.getAuditStatus() != 0) {
            return Result.error("课程已审核");
        }

        // 更新课程审核状态
        course.setAuditStatus(auditStatus);
        course.setUpdatedAt(LocalDateTime.now());
        courseMapper.updateCourse(course);

        return Result.success("审核成功");
    }

    @Override
    @Transactional
    public Result<?> deleteCourse(Integer courseId) {
        Course course = courseMapper.getCourseById(courseId);
        if (course == null) {
            return Result.error("课程不存在");
        }

        // 删除课程章节
        courseSectionMapper.deleteByCourseId(courseId);

        // 删除课程资料
        courseMaterialMapper.deleteByCourseId(courseId);

        // 删除课程
        courseMapper.deleteCourse(courseId);

        return Result.success("删除成功");
    }

    @Override
    public Result<?> getCourseStatistics() {
        // 统计总课程数
        Integer totalCourses = courseMapper.countAllCourses();

        // 统计待审核课程数
        Integer pendingCourses = courseMapper.countCoursesByAuditStatus(0);

        // 统计已通过课程数
        Integer approvedCourses = courseMapper.countCoursesByAuditStatus(1);

        // 统计已拒绝课程数
        Integer rejectedCourses = courseMapper.countCoursesByAuditStatus(2);

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalCourses", totalCourses);
        statistics.put("pendingCourses", pendingCourses);
        statistics.put("approvedCourses", approvedCourses);
        statistics.put("rejectedCourses", rejectedCourses);

        return Result.success(statistics);
    }

    /**
     * 构建课程Map
     */
    private Map<String, Object> buildCourseMap(Course course) {
        Map<String, Object> courseMap = new HashMap<>();
        courseMap.put("id", course.getId());
        courseMap.put("title", course.getTitle());
        courseMap.put("description", course.getDescription());
        courseMap.put("coverUrl", course.getCoverUrl());
        courseMap.put("price", course.getPrice());
        courseMap.put("categoryId", course.getCategoryId());
        courseMap.put("auditStatus", course.getAuditStatus());
        courseMap.put("status", course.getStatus());
        courseMap.put("submitTime", course.getCreatedAt());

        // 获取教师信息
        User teacher = loginMapper.getUserById(course.getTeacherId());
        if (teacher != null) {
            courseMap.put("teacherId", teacher.getId());
            courseMap.put("teacherName", teacher.getRealName());
        }

        return courseMap;
    }
}
