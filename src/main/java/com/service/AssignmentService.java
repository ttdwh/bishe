package com.service;

import com.entity.assignment;
import com.entity.Submission;
import com.entity.vo.AssignmentDetailVO;
import com.util.Result;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssignmentService {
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
     * @return 操作结果
     */
    boolean createAssignment(assignment assignment);
    
    /**
     * 更新作业信息
     * @param assignment 作业信息
     * @return 操作结果
     */
    boolean updateAssignment(assignment assignment);
    
    /**
     * 删除作业
     * @param id 作业ID
     * @return 操作结果
     */
    boolean deleteAssignment(Integer id);
    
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
     * @return 操作结果
     */
    boolean submitAssignment(Submission submission);
    
    /**
     * 提交作业（带图片）
     * @param assignmentId 作业ID
     * @param studentId 学生ID
     * @param content 提交内容
     * @param images 图片文件
     * @return 操作结果
     */
    Result<?> submitAssignmentWithImages(Integer assignmentId, Integer studentId, String content, List<MultipartFile> images);
    
    /**
     * 批改作业
     * @param submission 提交信息
     * @return 操作结果
     */
    boolean gradeAssignment(Submission submission);
    
    /**
     * 根据学生ID和作业ID获取提交信息
     * @param studentId 学生ID
     * @param assignmentId 作业ID
     * @return 提交信息
     */
    Submission getSubmissionByStudentIdAndAssignmentId(Integer studentId, Integer assignmentId);
    
    /**
     * 获取班级的作业列表（包含提交状态）
     * @param classId 班级ID
     * @param studentId 学生ID
     * @return 作业详情列表
     */
    List<AssignmentDetailVO> getClassAssignments(Integer classId, Integer studentId);
}
