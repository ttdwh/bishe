package com.service;

import com.entity.vo.StudentCourseVO;

import java.util.List;

public interface TeacherStudentService {
    /**
     * 根据课程ID获取学生列表
     * @param courseId 课程ID
     * @return 学生列表
     */
    List<StudentCourseVO> getStudentsByCourseId(Integer courseId);
    
    /**
     * 根据学生ID和课程ID获取学习记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 学生课程信息
     */
    StudentCourseVO getStudentCourseByStudentIdAndCourseId(Integer studentId, Integer courseId);
    
    /**
     * 根据学生ID和课程ID获取详细学习进度
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 详细学习进度
     */
    Object getStudentCourseProgress(Integer studentId, Integer courseId);
}