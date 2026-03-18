package com.controller;

import com.entity.Class;
import com.entity.StudentClass;
import com.entity.vo.ClassDetailVO;
import com.service.ClassService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/class")
public class ClassController {
    
    @Autowired
    private ClassService classService;
    
    /**
     * 根据教师ID获取班级列表
     * @param teacherId 教师ID
     * @return 班级列表
     */
    @GetMapping("/getClassesByTeacherId")
    public Result<?> getClassesByTeacherId(@RequestParam Integer teacherId) {
        List<Class> classes = classService.getClassesByTeacherId(teacherId);
        return Result.success(classes);
    }
    
    /**
     * 根据课程ID获取班级列表
     * @param courseId 课程ID
     * @return 班级列表
     */
    @GetMapping("/getClassesByCourseId")
    public Result<?> getClassesByCourseId(@RequestParam Integer courseId) {
        List<Class> classes = classService.getClassesByCourseId(courseId);
        return Result.success(classes);
    }
    
    /**
     * 根据班级ID获取班级信息
     * @param id 班级ID
     * @return 班级信息
     */
    @GetMapping("/getClassById")
    public Result<?> getClassById(@RequestParam Integer id) {
        Class clazz = classService.getClassById(id);
        return Result.success(clazz);
    }
    
    /**
     * 创建班级
     * @param clazz 班级信息
     * @return 操作结果
     */
    @PostMapping("/createClass")
    public Result<?> createClass(@RequestBody Class clazz) {
        boolean success = classService.createClass(clazz);
        return success ? Result.success() : Result.error("创建班级失败");
    }
    
    /**
     * 更新班级信息
     * @param clazz 班级信息
     * @return 操作结果
     */
    @PostMapping("/updateClass")
    public Result<?> updateClass(@RequestBody Class clazz) {
        boolean success = classService.updateClass(clazz);
        return success ? Result.success() : Result.error("更新班级失败");
    }
    
    /**
     * 删除班级
     * @param id 班级ID
     * @return 操作结果
     */
    @PostMapping("/deleteClass")
    public Result<?> deleteClass(@RequestParam Integer id) {
        boolean success = classService.deleteClass(id);
        return success ? Result.success() : Result.error("删除班级失败");
    }
    
    /**
     * 根据班级ID获取学生列表
     * @param classId 班级ID
     * @return 学生列表
     */
    @GetMapping("/getStudentsByClassId")
    public Result<?> getStudentsByClassId(@RequestParam Integer classId) {
        List<StudentClass> students = classService.getStudentsByClassId(classId);
        return Result.success(students);
    }
    
    /**
     * 添加学生到班级
     * @param studentId 学生ID
     * @param classId 班级ID
     * @return 操作结果
     */
    @PostMapping("/addStudentToClass")
    public Result<?> addStudentToClass(@RequestParam Integer studentId, @RequestParam Integer classId) {
        boolean success = classService.addStudentToClass(studentId, classId);
        return success ? Result.success() : Result.error("添加学生到班级失败");
    }
    
    /**
     * 从班级移除学生
     * @param studentId 学生ID
     * @param classId 班级ID
     * @return 操作结果
     */
    @PostMapping("/removeStudentFromClass")
    public Result<?> removeStudentFromClass(@RequestParam Integer studentId, @RequestParam Integer classId) {
        boolean success = classService.removeStudentFromClass(studentId, classId);
        return success ? Result.success() : Result.error("从班级移除学生失败");
    }
    
    /**
     * 根据学生ID获取班级列表
     * @param studentId 学生ID
     * @return 班级详情列表
     */
    @GetMapping("/getStudentClasses")
    public Result<?> getStudentClasses(@RequestParam Integer studentId) {
        List<ClassDetailVO> classes = classService.getClassesByStudentId(studentId);
        return Result.success(classes);
    }
    
    /**
     * 获取班级详情（包含课程和教师信息）
     * @param classId 班级ID
     * @param studentId 学生ID
     * @return 班级详情
     */
    @GetMapping("/getClassDetail")
    public Result<?> getClassDetail(@RequestParam Integer classId, @RequestParam Integer studentId) {
        ClassDetailVO classDetail = classService.getClassDetail(classId, studentId);
        return Result.success(classDetail);
    }
}
