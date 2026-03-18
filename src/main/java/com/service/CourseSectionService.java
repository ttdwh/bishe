package com.service;

import com.entity.CourseSection;
import com.util.Result;

import java.util.List;

public interface CourseSectionService {
    
    /**
     * 根据课程ID查询章节列表
     * @param courseId 课程ID
     * @return 章节列表
     */
    Result<?> getSectionsByCourseId(Integer courseId);
    
    /**
     * 根据ID查询章节
     * @param id 章节ID
     * @return 章节信息
     */
    Result<?> getSectionById(Integer id);
    
    /**
     * 添加章节
     * @param courseSection 章节信息
     * @return 结果
     */
    Result<?> addSection(CourseSection courseSection);
    
    /**
     * 更新章节
     * @param courseSection 章节信息
     * @return 结果
     */
    Result<?> updateSection(CourseSection courseSection);
    
    /**
     * 删除章节
     * @param id 章节ID
     * @return 结果
     */
    Result<?> deleteSection(Integer id);
    
    /**
     * 根据课程ID删除所有章节
     * @param courseId 课程ID
     * @return 结果
     */
    Result<?> deleteSectionsByCourseId(Integer courseId);
}