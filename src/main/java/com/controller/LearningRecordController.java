package com.controller;

import com.entity.LearningRecord;
import com.service.LearningRecordService;
import com.util.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * 学习记录控制器
 */
@RestController
@RequestMapping("/LearningRecord")
public class LearningRecordController {

    @Resource
    private LearningRecordService learningRecordService;

    /**
     * 保存学习进度
     * @param record 学习记录
     * @return 操作结果
     */
    @PostMapping("/saveProgress")
    public Result<?> saveProgress(@RequestBody LearningRecord record) {
        System.out.println("保存学习进度");
        learningRecordService.saveProgress(record);
        return Result.success("保存学习进度成功");
    }

    /**
     * 获取学习进度
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @return 学习记录
     */
    @GetMapping("/getProgress")
    public Result<?> getProgress(
            @RequestParam Integer studentId,
            @RequestParam Integer courseId,
            @RequestParam Integer sectionId
    ) {
        LearningRecord record = learningRecordService.getProgress(studentId, courseId, sectionId);
        return Result.success(record);
    }

    /**
     * 保存播放位置
     * @param record 播放位置信息
     * @return 操作结果
     */
    @PostMapping("/savePlaybackPosition")
    public Result<?> savePlaybackPosition(@RequestBody PlaybackPosition record) {
        learningRecordService.savePlaybackPosition(record.getStudentId(), record.getCourseId(), record.getSectionId(), record.getPosition());
        return Result.success("保存播放位置成功");
    }
    
    /**
     * 播放位置信息
     */
    static class PlaybackPosition {
        private Integer studentId;
        private Integer courseId;
        private Integer sectionId;
        private int position;
        
        public Integer getStudentId() {
            return studentId;
        }
        
        public void setStudentId(Integer studentId) {
            this.studentId = studentId;
        }
        
        public Integer getCourseId() {
            return courseId;
        }
        
        public void setCourseId(Integer courseId) {
            this.courseId = courseId;
        }
        
        public Integer getSectionId() {
            return sectionId;
        }
        
        public void setSectionId(Integer sectionId) {
            this.sectionId = sectionId;
        }
        
        public int getPosition() {
            return position;
        }
        
        public void setPosition(int position) {
            this.position = position;
        }
    }

    /**
     * 获取播放位置
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @return 播放位置（秒）
     */
    @GetMapping("/getPlaybackPosition")
    public Result<?> getPlaybackPosition(
            @RequestParam Integer studentId,
            @RequestParam Integer courseId,
            @RequestParam Integer sectionId
    ) {
        int position = learningRecordService.getPlaybackPosition(studentId, courseId, sectionId);
        return Result.success(position);
    }
}
