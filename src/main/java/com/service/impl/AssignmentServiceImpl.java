package com.service.impl;

import com.entity.assignment;
import com.entity.Submission;
import com.entity.vo.AssignmentDetailVO;
import com.mapper.AssignmentMapper;
import com.service.AssignmentService;
import com.service.MinioService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class AssignmentServiceImpl implements AssignmentService {
    
    @Autowired
    private AssignmentMapper assignmentMapper;
    
    @Autowired
    private MinioService minioService;
    
    @Override
    public List<assignment> getAssignmentsByTeacherId(Integer teacherId) {
        return assignmentMapper.getAssignmentsByTeacherId(teacherId);
    }
    
    @Override
    public List<assignment> getAssignmentsByClassId(Integer classId) {
        return assignmentMapper.getAssignmentsByClassId(classId);
    }
    
    @Override
    public assignment getAssignmentById(Integer id) {
        return assignmentMapper.getAssignmentById(id);
    }
    
    @Override
    public boolean createAssignment(assignment assignment) {
        return assignmentMapper.insert(assignment) > 0;
    }
    
    @Override
    public boolean updateAssignment(assignment assignment) {
        return assignmentMapper.update(assignment) > 0;
    }
    
    @Override
    public boolean deleteAssignment(Integer id) {
        return assignmentMapper.delete(id) > 0;
    }
    
    @Override
    public List<Submission> getSubmissionsByAssignmentId(Integer assignmentId) {
        return assignmentMapper.getSubmissionsByAssignmentId(assignmentId);
    }
    
    @Override
    public Submission getSubmissionById(Integer id) {
        return assignmentMapper.getSubmissionById(id);
    }
    
    @Override
    public boolean submitAssignment(Submission submission) {
        return assignmentMapper.submitAssignment(submission) > 0;
    }
    
    @Override
    public boolean gradeAssignment(Submission submission) {
        return assignmentMapper.gradeAssignment(submission) > 0;
    }
    
    @Override
    public Submission getSubmissionByStudentIdAndAssignmentId(Integer studentId, Integer assignmentId) {
        return assignmentMapper.getSubmissionByStudentIdAndAssignmentId(studentId, assignmentId);
    }
    
    @Override
    public List<AssignmentDetailVO> getClassAssignments(Integer classId, Integer studentId) {
        return assignmentMapper.getClassAssignments(classId, studentId);
    }
    
    @Override
    public Result<?> submitAssignmentWithImages(Integer assignmentId, Integer studentId, String content, List<MultipartFile> images) {
        try {
            // 上传图片到 MinIO
            List<String> imageUrls = new ArrayList<>();
            if (images != null && !images.isEmpty()) {
                for (MultipartFile image : images) {
                    String url = minioService.uploadFile(image);
                    imageUrls.add(url);
                }
            }
            
            // 创建提交记录
            Submission submission = new Submission();
            submission.setAssignmentId(assignmentId);
            submission.setStudentId(studentId);
            submission.setContent(content);
            submission.setImageUrls(String.join(",", imageUrls));
            
            boolean success = assignmentMapper.submitAssignment(submission) > 0;
            if (success) {
                return Result.success(submission);
            } else {
                return Result.error("提交作业失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("提交失败：" + e.getMessage());
        }
    }
}
