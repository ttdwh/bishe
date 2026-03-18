package com.controller;

import com.entity.vo.StudentCourseVO;
import com.service.TeacherStudentService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("teacher/student")
public class TeacherStudentController {
    
    @Autowired
    private TeacherStudentService teacherStudentService;
    
    /**
     * 根据课程ID获取学生列表
     * @param courseId 课程ID
     * @return 学生列表
     */
    @GetMapping("getStudentsByCourseId")
    public Result<?> getStudentsByCourseId(@RequestParam Integer courseId) {
        List<StudentCourseVO> students = teacherStudentService.getStudentsByCourseId(courseId);
        return Result.success(students);
    }
    
    /**
     * 根据学生ID和课程ID获取学习记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 学生课程信息
     */
    @GetMapping("getStudentDetail")
    public Result<?> getStudentDetail(
            @RequestParam Integer studentId, 
            @RequestParam Integer courseId
    ) {
        StudentCourseVO studentCourse = teacherStudentService.getStudentCourseByStudentIdAndCourseId(studentId, courseId);
        return Result.success(studentCourse);
    }
    
    /**
     * 根据学生ID和课程ID获取详细学习进度
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 详细学习进度
     */
    @GetMapping("getStudentCourseProgress")
    public Result<?> getStudentCourseProgress(
            @RequestParam Integer studentId, 
            @RequestParam Integer courseId
    ) {
        Object progressDetail = teacherStudentService.getStudentCourseProgress(studentId, courseId);
        return Result.success(progressDetail);
    }
}