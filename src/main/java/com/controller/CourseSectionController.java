package com.controller;

import com.entity.CourseSection;
import com.service.CourseSectionService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("CourseSection")
public class CourseSectionController {

    @Autowired
    private CourseSectionService courseSectionService;

    /**
     * 根据课程ID获取章节列表
     * @param courseId 课程ID
     * @return
     */
    @GetMapping("getSectionsByCourseId")
    public Result<?> getSectionsByCourseId(@RequestParam Integer courseId) {
        return courseSectionService.getSectionsByCourseId(courseId);
    }

    /**
     * 根据ID获取章节
     * @param id 章节ID
     * @return
     */
    @GetMapping("getSectionById")
    public Result<?> getSectionById(@RequestParam Integer id) {
        return courseSectionService.getSectionById(id);
    }

    /**
     * 添加章节
     * @param courseSection 章节信息
     * @return
     */
    @PostMapping("addSection")
    public Result<?> addSection(@RequestBody CourseSection courseSection) {
        return courseSectionService.addSection(courseSection);
    }

    /**
     * 更新章节
     * @param courseSection 章节信息
     * @return
     */
    @PostMapping("updateSection")
    public Result<?> updateSection(@RequestBody CourseSection courseSection) {
        return courseSectionService.updateSection(courseSection);
    }

    /**
     * 删除章节
     * @param params 参数对象
     * @return
     */
    @PostMapping("deleteSection")
    public Result<?> deleteSection(@RequestBody Map<String, Integer> params) {
        Integer id = params.get("id");
        return courseSectionService.deleteSection(id);
    }
}