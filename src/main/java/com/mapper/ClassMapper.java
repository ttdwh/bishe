package com.mapper;

import com.entity.Class;
import com.entity.StudentClass;
import com.entity.vo.ClassDetailVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface ClassMapper {
    /**
     * 根据教师ID获取班级列表
     * @param teacherId 教师ID
     * @return 班级列表
     */
    List<Class> getClassesByTeacherId(Integer teacherId);
    
    /**
     * 根据课程ID获取班级列表
     * @param courseId 课程ID
     * @return 班级列表
     */
    List<Class> getClassesByCourseId(Integer courseId);
    
    /**
     * 根据班级ID获取班级信息
     * @param id 班级ID
     * @return 班级信息
     */
    Class getClassById(Integer id);
    
    /**
     * 创建班级
     * @param clazz 班级信息
     * @return 影响行数
     */
    int insert(Class clazz);
    
    /**
     * 更新班级信息
     * @param clazz 班级信息
     * @return 影响行数
     */
    int update(Class clazz);
    
    /**
     * 删除班级
     * @param id 班级ID
     * @return 影响行数
     */
    int delete(Integer id);
    
    /**
     * 根据班级ID获取学生列表
     * @param classId 班级ID
     * @return 学生班级关联列表
     */
    List<StudentClass> getStudentsByClassId(Integer classId);
    
    /**
     * 添加学生到班级
     * @param studentClass 学生班级关联
     * @return 影响行数
     */
    int addStudentToClass(StudentClass studentClass);
    
    /**
     * 从班级移除学生
     * @param studentId 学生ID
     * @param classId 班级ID
     * @return 影响行数
     */
    int removeStudentFromClass(Integer studentId, Integer classId);
    
    /**
     * 根据学生ID获取班级列表
     * @param studentId 学生ID
     * @return 班级详情列表
     */
    List<ClassDetailVO> getClassesByStudentId(Integer studentId);
    
    /**
     * 获取班级详情（包含课程和教师信息）
     * @param classId 班级ID
     * @param studentId 学生ID
     * @return 班级详情
     */
    ClassDetailVO getClassDetail(@Param("classId") Integer classId, @Param("studentId") Integer studentId);
}
