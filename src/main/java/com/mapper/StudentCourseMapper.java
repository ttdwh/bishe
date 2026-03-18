package com.mapper;

import com.entity.StudentCourse;
import com.entity.vo.StudentCourseVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
@Mapper
public interface StudentCourseMapper {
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
     * 插入学生课程记录
     * @param studentCourse 学生课程信息
     * @return 影响行数
     */
    int insert(StudentCourse studentCourse);
    
    /**
     * 根据学生ID和课程ID删除记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 影响行数
     */
    int deleteByStudentIdAndCourseId(Integer studentId, Integer courseId);
}