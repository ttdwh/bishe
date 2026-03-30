package com.controller;

import com.entity.Course;
import com.service.CourseService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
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
    
    /**
     * 根据教师ID获取课程列表
     * @param teacherId 教师ID
     * @return
     */
    @GetMapping("getTeacherCourses")
    public Result<?> getTeacherCourses(@RequestParam Integer teacherId){
        return courseService.getTeacherCourses(teacherId);
    }
    
    /**
     * 根据学生ID获取课程列表
     * @param studentId 学生ID
     * @return
     */
    @GetMapping("getStudentCourses")
    public Result<?> getStudentCourses(@RequestParam Integer studentId){
        return courseService.getStudentCourses(studentId);
    }
    
    /**
     * 添加课程
     * @param course 课程信息
     * @return
     */
    @PostMapping("addCourse")
    public Result<?> addCourse(@RequestBody Course course){
        return courseService.addCourse(course);
    }
    
    /**
     * 更新课程信息
     * @param course 课程信息
     * @return
     */
    @PostMapping("updateCourse")
    public Result<?> updateCourse(@RequestBody Course course){
        return courseService.updateCourse(course);
    }
    
    /**
     * 更新课程状态（上架/下架）
     * @param params 参数对象
     * @return
     */
    @PostMapping("updateCourseStatus")
    public Result<?> updateCourseStatus(@RequestBody Map<String, Integer> params){
        Integer courseId = params.get("courseId");
        Integer status = params.get("status");
        return courseService.updateCourseStatus(courseId, status);
    }
    
    /**
     * 删除课程
     * @param courseId 课程ID
     * @return
     */
    @PostMapping("deleteCourse")
    public Result<?> deleteCourse(@RequestBody Map<String, Integer> params){
        Integer courseId = params.get("courseId");
        return courseService.deleteCourse(courseId);
    }
    
    /**
     * 根据教师ID获取相关课程
     * @param teacherId 教师ID
     * @return 课程列表
     */
    @GetMapping("getRelatedCourses")
    public Result<?> getRelatedCourses(@RequestParam Integer teacherId){
        return courseService.getTeacherCourses(teacherId);
    }
}