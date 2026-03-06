package com.controller.student;

import com.service.CourseService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
/**
 * @author : xujiankang
 * @description : 课程控制器
 * @date : 2022/2/12 17:05
 **/
@RestController
@RequestMapping("Course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * 获取课程列表
     * @param categoryId 分类id
     * @return
     */
    @GetMapping("getCourseList")
    public Result<?> getCourseList(@RequestParam(required = false) Integer categoryId){
        return courseService.getCourseList(categoryId);
    }

    /**
     * 获取课程详情
     * @param courseId 课程ID
     * @return
     */
    @GetMapping("getCourseDetail")
    public Result<?> getCourseDetail(@RequestParam Integer courseId){
        return courseService.getCourseDetail(courseId);
    }
}