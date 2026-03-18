package com.service.impl;

import com.entity.CourseSection;
import com.mapper.CourseSectionMapper;
import com.service.CourseSectionService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CourseSectionServiceImpl implements CourseSectionService {

    @Autowired
    private CourseSectionMapper courseSectionMapper;

    @Override
    public Result<?> getSectionsByCourseId(Integer courseId) {
        List<CourseSection> sections = courseSectionMapper.selectByCourseId(courseId);
        return Result.success(sections);
    }

    @Override
    public Result<?> getSectionById(Integer id) {
        CourseSection section = courseSectionMapper.selectById(id);
        if (section != null) {
            return Result.success(section);
        } else {
            return Result.error("章节不存在");
        }
    }

    @Override
    public Result<?> addSection(CourseSection courseSection) {
        courseSection.setCreatedAt(LocalDateTime.now());
        int result = courseSectionMapper.insert(courseSection);
        if (result > 0) {
            return Result.success(courseSection.getId());
        } else {
            return Result.error("章节添加失败");
        }
    }

    @Override
    public Result<?> updateSection(CourseSection courseSection) {
        int result = courseSectionMapper.update(courseSection);
        if (result > 0) {
            return Result.success("章节更新成功");
        } else {
            return Result.error("章节更新失败");
        }
    }

    @Override
    public Result<?> deleteSection(Integer id) {
        int result = courseSectionMapper.deleteById(id);
        if (result > 0) {
            return Result.success("章节删除成功");
        } else {
            return Result.error("章节删除失败");
        }
    }

    @Override
    public Result<?> deleteSectionsByCourseId(Integer courseId) {
        int result = courseSectionMapper.deleteByCourseId(courseId);
        return Result.success("删除了" + result + "个章节");
    }
}