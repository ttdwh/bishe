package com.service.impl;

import com.entity.vo.StudentCourseVO;
import com.mapper.LearningRecordMapper;
import com.mapper.StudentCourseMapper;
import com.service.TeacherStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TeacherStudentServiceImpl implements TeacherStudentService {
    
    @Autowired
    private StudentCourseMapper studentCourseMapper;
    
    @Autowired
    private LearningRecordMapper learningRecordMapper;
    
    @Override
    public List<StudentCourseVO> getStudentsByCourseId(Integer courseId) {
        List<StudentCourseVO> students = studentCourseMapper.getStudentsByCourseId(courseId);
        // 计算学习进度
        for (StudentCourseVO student : students) {
            if (student.getTotalCount() > 0) {
                int progress = (student.getCompletedCount() * 100) / student.getTotalCount();
                student.setProgress(progress);
            } else {
                student.setProgress(0);
            }
        }
        return students;
    }
    
    @Override
    public StudentCourseVO getStudentCourseByStudentIdAndCourseId(Integer studentId, Integer courseId) {
        StudentCourseVO studentCourse = studentCourseMapper.getStudentCourseByStudentIdAndCourseId(studentId, courseId);
        if (studentCourse != null && studentCourse.getTotalCount() > 0) {
            int progress = (studentCourse.getCompletedCount() * 100) / studentCourse.getTotalCount();
            studentCourse.setProgress(progress);
        }
        return studentCourse;
    }
    
    @Override
    public Object getStudentCourseProgress(Integer studentId, Integer courseId) {
        // 获取学生课程基本信息
        StudentCourseVO studentCourse = studentCourseMapper.getStudentCourseByStudentIdAndCourseId(studentId, courseId);
        
        if (studentCourse == null) {
            return null;
        }
        
        // 计算学习进度
        int progress = 0;
        if (studentCourse.getTotalCount() > 0) {
            progress = (studentCourse.getCompletedCount() * 100) / studentCourse.getTotalCount();
        }
        
        // 获取详细的学习记录
        List<Map<String, Object>> learningRecords = learningRecordMapper.getLearningRecordsByStudentIdAndCourseId(studentId, courseId);
        
        // 构建返回结果
        Map<String, Object> result = new HashMap<>();
        result.put("progress", progress);
        result.put("completedCount", studentCourse.getCompletedCount());
        result.put("totalCount", studentCourse.getTotalCount());
        result.put("lastStudyTime", studentCourse.getLastStudyTime());
        result.put("lessons", learningRecords);
        
        return result;
    }
}