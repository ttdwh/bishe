package com.mapper;

import com.entity.assignment;
import com.entity.Submission;
import com.entity.vo.AssignmentDetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface AssignmentMapper {
    /**
     * 根据教师ID获取作业列表
     * @param teacherId 教师ID
     * @return 作业列表
     */
    List<assignment> getAssignmentsByTeacherId(Integer teacherId);
    
    /**
     * 根据班级ID获取作业列表
     * @param classId 班级ID
     * @return 作业列表
     */
    List<assignment> getAssignmentsByClassId(Integer classId);
    
    /**
     * 根据作业ID获取作业信息
     * @param id 作业ID
     * @return 作业信息
     */
    assignment getAssignmentById(Integer id);
    
    /**
     * 创建作业
     * @param assignment 作业信息
     * @return 影响行数
     */
    int insert(assignment assignment);
    
    /**
     * 更新作业信息
     * @param assignment 作业信息
     * @return 影响行数
     */
    int update(assignment assignment);
    
    /**
     * 删除作业
     * @param id 作业ID
     * @return 影响行数
     */
    int delete(Integer id);
    
    /**
     * 根据作业ID获取提交列表
     * @param assignmentId 作业ID
     * @return 提交列表
     */
    List<Submission> getSubmissionsByAssignmentId(Integer assignmentId);
    
    /**
     * 根据提交ID获取提交信息
     * @param id 提交ID
     * @return 提交信息
     */
    Submission getSubmissionById(Integer id);
    
    /**
     * 提交作业
     * @param submission 提交信息
     * @return 影响行数
     */
    int submitAssignment(Submission submission);
    
    /**
     * 批改作业
     * @param submission 提交信息
     * @return 影响行数
     */
    int gradeAssignment(Submission submission);
    
    /**
     * 根据学生ID和作业ID获取提交信息
     * @param studentId 学生ID
     * @param assignmentId 作业ID
     * @return 提交信息
     */
    Submission getSubmissionByStudentIdAndAssignmentId(@Param("studentId") Integer studentId, @Param("assignmentId") Integer assignmentId);
    
    /**
     * 获取班级的作业列表（包含提交状态）
     * @param classId 班级ID
     * @param studentId 学生ID
     * @return 作业详情列表
     */
    List<AssignmentDetailVO> getClassAssignments(@Param("classId") Integer classId, @Param("studentId") Integer studentId);
}
