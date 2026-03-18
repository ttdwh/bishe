package com.service;

import com.entity.CourseMaterial;
import com.util.Result;

import java.util.List;

public interface CourseMaterialService {
    
    /**
     * 根据课程ID查询资料列表
     * @param courseId 课程ID
     * @return 资料列表
     */
    Result<?> getMaterialsByCourseId(Integer courseId);
    
    /**
     * 根据ID查询资料
     * @param id 资料ID
     * @return 资料信息
     */
    Result<?> getMaterialById(Integer id);
    
    /**
     * 添加资料
     * @param courseMaterial 资料信息
     * @return 结果
     */
    Result<?> addMaterial(CourseMaterial courseMaterial);
    
    /**
     * 更新资料
     * @param courseMaterial 资料信息
     * @return 结果
     */
    Result<?> updateMaterial(CourseMaterial courseMaterial);
    
    /**
     * 删除资料
     * @param id 资料ID
     * @return 结果
     */
    Result<?> deleteMaterial(Integer id);
    
    /**
     * 根据课程ID删除所有资料
     * @param courseId 课程ID
     * @return 结果
     */
    Result<?> deleteMaterialsByCourseId(Integer courseId);
    
    /**
     * 下载资料
     * @param id 资料ID
     * @return 资料信息
     */
    CourseMaterial getMaterialForDownload(Integer id);
}