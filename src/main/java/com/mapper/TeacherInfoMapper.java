package com.mapper;

import com.entity.TeacherInfo;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 教师信息Mapper
 */
@Mapper
public interface TeacherInfoMapper {

    /**
     * 根据用户ID获取教师信息
     */
    @Select("SELECT * FROM teacher_info WHERE user_id = #{userId}")
    TeacherInfo getByUserId(Integer userId);

    /**
     * 插入教师信息
     */
    @Insert("INSERT INTO teacher_info (user_id, intro, qualification, audit_status, audit_remark, create_time, update_time) " +
            "VALUES (#{userId}, #{intro}, #{qualification}, #{auditStatus}, #{auditRemark}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(TeacherInfo teacherInfo);

    /**
     * 更新教师信息
     */
    @Update("UPDATE teacher_info SET intro = #{intro}, qualification = #{qualification}, " +
            "audit_status = #{auditStatus}, audit_remark = #{auditRemark}, update_time = #{updateTime} " +
            "WHERE id = #{id}")
    int update(TeacherInfo teacherInfo);

    /**
     * 根据用户ID删除教师信息
     */
    @Delete("DELETE FROM teacher_info WHERE user_id = #{userId}")
    int deleteByUserId(Integer userId);

    /**
     * 统计待审核教师数量
     */
    @Select("SELECT COUNT(*) FROM teacher_info WHERE audit_status = 0")
    Integer countPendingTeachers();

    /**
     * 获取所有待审核的教师列表
     */
    @Select("SELECT * FROM teacher_info WHERE audit_status = 0")
    List<TeacherInfo> getPendingTeachers();
}
