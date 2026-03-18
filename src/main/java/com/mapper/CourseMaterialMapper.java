package com.mapper;

import com.entity.CourseMaterial;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CourseMaterialMapper {
    
    /**
     * 根据课程ID查询资料列表
     * @param courseId 课程ID
     * @return 资料列表
     */
    List<CourseMaterial> selectByCourseId(Integer courseId);
    
    /**
     * 根据ID查询资料
     * @param id 资料ID
     * @return 资料信息
     */
    CourseMaterial selectById(Integer id);
    
    /**
     * 添加资料
     * @param courseMaterial 资料信息
     * @return 影响行数
     */
    int insert(CourseMaterial courseMaterial);
    
    /**
     * 更新资料
     * @param courseMaterial 资料信息
     * @return 影响行数
     */
    int update(CourseMaterial courseMaterial);
    
    /**
     * 删除资料
     * @param id 资料ID
     * @return 影响行数
     */
    int deleteById(Integer id);
    
    /**
     * 根据课程ID删除所有资料
     * @param courseId 课程ID
     * @return 影响行数
     */
    int deleteByCourseId(Integer courseId);

    /**
     * 统计课程资料数量
     * @param courseId 课程ID
     * @return 资料数量
     */
    @Select("SELECT COUNT(*) FROM course_material WHERE course_id = #{courseId}")
    int countByCourseId(Integer courseId);
}
