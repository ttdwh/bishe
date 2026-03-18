package com.service.impl;

import com.entity.LearningRecord;
import com.mapper.LearningRecordMapper;
import com.service.LearningRecordService;
import com.util.RedisUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

/**
 * 学习记录服务实现
 */
@Service
public class LearningRecordServiceImpl implements LearningRecordService {
    
    @Resource
    private LearningRecordMapper learningRecordMapper;
    
    @Resource
    private RedisUtils redisUtils;
    
    // Redis键前缀
    private static final String PLAYBACK_POSITION_PREFIX = "playback:position:";
    
    @Override
    public void saveProgress(LearningRecord record) {
        // 先查询是否已存在记录
        LearningRecord existingRecord = learningRecordMapper.getByStudentCourseSection(
                record.getStudentId(), 
                record.getCourseId(), 
                record.getSectionId()
        );
        
        // 只有在新进度大于旧进度时才更新数据库
        if (existingRecord == null || record.getProgress() > existingRecord.getProgress()) {
            record.setLastWatchTime(LocalDateTime.now());
            record.setUpdatedAt(LocalDateTime.now());
            if (record.getCreatedAt() == null) {
                record.setCreatedAt(LocalDateTime.now());
            }
            learningRecordMapper.saveOrUpdate(record);
        }
    }
    
    @Override
    public void savePlaybackPosition(Integer studentId, Integer courseId, Integer sectionId, int position) {
        // 保存播放位置到Redis
        String key = PLAYBACK_POSITION_PREFIX + studentId + ":" + courseId + ":" + sectionId;
        redisUtils.set(key, String.valueOf(position), 7 * 24 * 60 * 60, TimeUnit.SECONDS); // 7天过期
    }
    
    @Override
    public int getPlaybackPosition(Integer studentId, Integer courseId, Integer sectionId) {
        // 从Redis获取播放位置
        String key = PLAYBACK_POSITION_PREFIX + studentId + ":" + courseId + ":" + sectionId;
        String positionStr = redisUtils.get(key);
        return positionStr != null ? Integer.parseInt(positionStr) : 0;
    }
    
    @Override
    public LearningRecord getProgress(Integer studentId, Integer courseId, Integer sectionId) {
        return learningRecordMapper.getByStudentCourseSection(studentId, courseId, sectionId);
    }
}
