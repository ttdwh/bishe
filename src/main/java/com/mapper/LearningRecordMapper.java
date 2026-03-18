package com.mapper;

import com.entity.LearningRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 学习记录Mapper
 */
@Mapper
public interface LearningRecordMapper {
    /**
     * 保存或更新学习记录
     * @param record 学习记录
     * @return 影响行数
     */
    int saveOrUpdate(LearningRecord record);
    
    /**
     * 根据学生ID、课程ID和章节ID获取学习记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @param sectionId 章节ID
     * @return 学习记录
     */
    LearningRecord getByStudentCourseSection(
            @Param("studentId") Integer studentId,
            @Param("courseId") Integer courseId,
            @Param("sectionId") Integer sectionId
    );
    
    /**
     * 根据学生ID和课程ID获取详细学习记录
     * @param studentId 学生ID
     * @param courseId 课程ID
     * @return 学习记录列表
     */
    List<Map<String, Object>> getLearningRecordsByStudentIdAndCourseId(
            @Param("studentId") Integer studentId,
            @Param("courseId") Integer courseId
    );
}
