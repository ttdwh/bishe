package com.mapper;

import com.entity.Course;
import com.vo.CourseVO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CourseMapper {
    List<CourseVO> selectCourseList(Integer categoryId);

    List<CourseVO> selectCourseDetail(Integer courseId);
    
    List<CourseVO> selectTeacherCourses(Integer teacherId);
    
    List<CourseVO> selectStudentCourses(Integer studentId);
    
    int insertCourse(Course course);
    
    int updateCourse(Course course);
    
    int updateCourseStatus(Course course);
    
    int deleteCourse(Integer courseId);
    
    List<Course> searchCourses(String keyword);

    /**
     * 根据ID获取课程
     */
    @Select("SELECT * FROM course WHERE id = #{courseId}")
    Course getCourseById(Integer courseId);

    /**
     * 根据审核状态获取课程列表
     */
    @Select("SELECT * FROM course WHERE audit_status = #{auditStatus} ORDER BY created_at DESC LIMIT #{offset}, #{pageSize}")
    List<Course> getCoursesByAuditStatus(@Param("auditStatus") Integer auditStatus, 
                                        @Param("offset") Integer offset, 
                                        @Param("pageSize") Integer pageSize);

    /**
     * 获取已审核课程列表（审核状态不为0）
     */
    @Select("SELECT * FROM course WHERE audit_status != 0 ORDER BY created_at DESC LIMIT #{offset}, #{pageSize}")
    List<Course> getCoursesByAuditStatusNotZero(@Param("offset") Integer offset, 
                                                @Param("pageSize") Integer pageSize);

    /**
     * 根据审核状态统计课程数量
     */
    @Select("SELECT COUNT(*) FROM course WHERE audit_status = #{auditStatus}")
    Integer countCoursesByAuditStatus(@Param("auditStatus") Integer auditStatus);

    /**
     * 统计已审核课程数量（审核状态不为0）
     */
    @Select("SELECT COUNT(*) FROM course WHERE audit_status != 0")
    Integer countCoursesByAuditStatusNotZero();

    /**
     * 统计所有课程数量
     */
    @Select("SELECT COUNT(*) FROM course")
    Integer countAllCourses();
}
