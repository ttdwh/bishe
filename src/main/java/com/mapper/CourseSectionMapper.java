package com.mapper;

import com.entity.CourseSection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CourseSectionMapper {
    
    /**
     * 根据课程ID查询章节列表
     * @param courseId 课程ID
     * @return 章节列表
     */
    List<CourseSection> selectByCourseId(Integer courseId);
    
    /**
     * 根据ID查询章节
     * @param id 章节ID
     * @return 章节信息
     */
    CourseSection selectById(Integer id);
    
    /**
     * 添加章节
     * @param courseSection 章节信息
     * @return 影响行数
     */
    int insert(CourseSection courseSection);
    
    /**
     * 更新章节
     * @param courseSection 章节信息
     * @return 影响行数
     */
    int update(CourseSection courseSection);
    
    /**
     * 删除章节
     * @param id 章节ID
     * @return 影响行数
     */
    int deleteById(Integer id);
    
    /**
     * 根据课程ID删除所有章节
     * @param courseId 课程ID
     * @return 影响行数
     */
    int deleteByCourseId(Integer courseId);

    /**
     * 统计课程章节数量
     * @param courseId 课程ID
     * @return 章节数量
     */
    @Select("SELECT COUNT(*) FROM course_section WHERE course_id = #{courseId}")
    int countByCourseId(Integer courseId);
}
