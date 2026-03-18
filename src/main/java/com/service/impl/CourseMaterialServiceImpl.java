package com.service.impl;

import com.entity.CourseMaterial;
import com.mapper.CourseMaterialMapper;
import com.service.CourseMaterialService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseMaterialServiceImpl implements CourseMaterialService {

    @Autowired
    private CourseMaterialMapper courseMaterialMapper;

    @Override
    public Result<?> getMaterialsByCourseId(Integer courseId) {
        List<CourseMaterial> materials = courseMaterialMapper.selectByCourseId(courseId);
        return Result.success(materials);
    }

    @Override
    public Result<?> getMaterialById(Integer id) {
        CourseMaterial material = courseMaterialMapper.selectById(id);
        if (material != null) {
            return Result.success(material);
        } else {
            return Result.error("资料不存在");
        }
    }

    @Override
    public Result<?> addMaterial(CourseMaterial courseMaterial) {
        courseMaterial.setCreatedAt(LocalDateTime.now());
        int result = courseMaterialMapper.insert(courseMaterial);
        if (result > 0) {
            return Result.success(courseMaterial.getId());
        } else {
            return Result.error("资料添加失败");
        }
    }

    @Override
    public Result<?> updateMaterial(CourseMaterial courseMaterial) {
        int result = courseMaterialMapper.update(courseMaterial);
        if (result > 0) {
            return Result.success("资料更新成功");
        } else {
            return Result.error("资料更新失败");
        }
    }

    @Override
    public Result<?> deleteMaterial(Integer id) {
        int result = courseMaterialMapper.deleteById(id);
        if (result > 0) {
            return Result.success("资料删除成功");
        } else {
            return Result.error("资料删除失败");
        }
    }

    @Override
    public Result<?> deleteMaterialsByCourseId(Integer courseId) {
        int result = courseMaterialMapper.deleteByCourseId(courseId);
        return Result.success("删除了" + result + "个资料");
    }

    @Override
    public CourseMaterial getMaterialForDownload(Integer id) {
        return courseMaterialMapper.selectById(id);
    }
}