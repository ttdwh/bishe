package com.service;

import com.entity.LearningRecord;

/**
 * 学习记录服务
 */
public interface LearningRecordService {
    /**
     * 保存学习进度
     * @param record 学习记录
     */
    void saveProgress(LearningRecord record);
    
    /**
     * 获取学习进度
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @return 学习记录
     */
    LearningRecord getProgress(Integer studentId, Integer courseId, Integer sectionId);
    
    /**
     * 保存播放位置
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @param position 播放位置（秒）
     */
    void savePlaybackPosition(Integer studentId, Integer courseId, Integer sectionId, int position);
    
    /**
     * 获取播放位置
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @return 播放位置（秒）
     */
    int getPlaybackPosition(Integer studentId, Integer courseId, Integer sectionId);
}
