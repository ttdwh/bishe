package com.controller;

import com.entity.assignment;
import com.entity.Submission;
import com.entity.vo.AssignmentDetailVO;
import com.service.AssignmentService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/assignment")
public class AssignmentController {
    
    @Autowired
    private AssignmentService assignmentService;
    
    /**
     * 根据教师ID获取作业列表
     * @param teacherId 教师ID
     * @return 作业列表
     */
    @GetMapping("/getAssignmentsByTeacherId")
    public Result<?> getAssignmentsByTeacherId(@RequestParam Integer teacherId) {
        List<assignment> assignments = assignmentService.getAssignmentsByTeacherId(teacherId);
        return Result.success(assignments);
    }
    
    /**
     * 根据班级ID获取作业列表
     * @param classId 班级ID
     * @return 作业列表
     */
    @GetMapping("/getAssignmentsByClassId")
    public Result<?> getAssignmentsByClassId(@RequestParam Integer classId) {
        List<assignment> assignments = assignmentService.getAssignmentsByClassId(classId);
        return Result.success(assignments);
    }
    
    /**
     * 根据作业ID获取作业信息
     * @param id 作业ID
     * @return 作业信息
     */
    @GetMapping("/getAssignmentById")
    public Result<?> getAssignmentById(@RequestParam Integer id) {
        assignment assignment = assignmentService.getAssignmentById(id);
        return Result.success(assignment);
    }
    
    /**
     * 创建作业
     * @param assignment 作业信息
     * @return 操作结果
     */
    @PostMapping("/createAssignment")
    public Result<?> createAssignment(@RequestBody assignment assignment) {
        boolean success = assignmentService.createAssignment(assignment);
        return success ? Result.success() : Result.error("创建作业失败");
    }
    
    /**
     * 更新作业信息
     * @param assignment 作业信息
     * @return 操作结果
     */
    @PostMapping("/updateAssignment")
    public Result<?> updateAssignment(@RequestBody assignment assignment) {
        boolean success = assignmentService.updateAssignment(assignment);
        return success ? Result.success() : Result.error("更新作业失败");
    }
    
    /**
     * 删除作业
     * @param id 作业ID
     * @return 操作结果
     */
    @PostMapping("/deleteAssignment")
    public Result<?> deleteAssignment(@RequestParam Integer id) {
        boolean success = assignmentService.deleteAssignment(id);
        return success ? Result.success() : Result.error("删除作业失败");
    }
    
    /**
     * 根据作业ID获取提交列表
     * @param assignmentId 作业ID
     * @return 提交列表
     */
    @GetMapping("/getSubmissionsByAssignmentId")
    public Result<?> getSubmissionsByAssignmentId(@RequestParam Integer assignmentId) {
        List<Submission> submissions = assignmentService.getSubmissionsByAssignmentId(assignmentId);
        return Result.success(submissions);
    }
    
    /**
     * 根据提交ID获取提交信息
     * @param id 提交ID
     * @return 提交信息
     */
    @GetMapping("/getSubmissionById")
    public Result<?> getSubmissionById(@RequestParam Integer id) {
        Submission submission = assignmentService.getSubmissionById(id);
        return Result.success(submission);
    }
    
    /**
     * 提交作业
     * @param submission 提交信息
     * @return 操作结果
     */
    @PostMapping("/submit")
    public Result<?> submitAssignment(@RequestBody Submission submission) {
        System.out.println("收到作业提交请求");
        System.out.println("assignmentId: " + submission.getAssignmentId());
        System.out.println("studentId: " + submission.getStudentId());
        System.out.println("content: " + submission.getContent());
        System.out.println("imageUrls: " + submission.getImageUrls());
        
        boolean success = assignmentService.submitAssignment(submission);
        System.out.println("提交结果: " + success);
        return success ? Result.success() : Result.error("提交作业失败");
    }
    
    /**
     * 提交作业（带图片）
     * @param assignmentId 作业ID
     * @param studentId 学生ID
     * @param content 提交内容
     * @param images 图片文件
     * @return 操作结果
     */
    @PostMapping("/submitWithImages")
    public Result<?> submitAssignmentWithImages(
            @RequestParam Integer assignmentId,
            @RequestParam Integer studentId,
            @RequestParam String content,
            @RequestPart(required = false) List<MultipartFile> images) {
        return assignmentService.submitAssignmentWithImages(assignmentId, studentId, content, images);
    }
    
    /**
     * 批改作业
     * @param submission 提交信息
     * @return 操作结果
     */
    @PostMapping("/gradeAssignment")
    public Result<?> gradeAssignment(@RequestBody Submission submission) {
        boolean success = assignmentService.gradeAssignment(submission);
        return success ? Result.success() : Result.error("批改作业失败");
    }
    
    /**
     * 根据学生ID和作业ID获取提交信息
     * @param studentId 学生ID
     * @param assignmentId 作业ID
     * @return 提交信息
     */
    @GetMapping("/getSubmission")
    public Result<?> getSubmissionByStudentIdAndAssignmentId(
            @RequestParam Integer studentId, 
            @RequestParam Integer assignmentId
    ) {
        Submission submission = assignmentService.getSubmissionByStudentIdAndAssignmentId(studentId, assignmentId);
        return Result.success(submission);
    }
    
    /**
     * 获取班级的作业列表（包含提交状态）
     * @param classId 班级ID
     * @param studentId 学生ID
     * @return 作业详情列表
     */
    @GetMapping("/getClassAssignments")
    public Result<?> getClassAssignments(
            @RequestParam Integer classId,
            @RequestParam Integer studentId
    ) {
        List<AssignmentDetailVO> assignments = assignmentService.getClassAssignments(classId, studentId);
        return Result.success(assignments);
    }
}
