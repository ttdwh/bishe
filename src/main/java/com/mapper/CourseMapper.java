package com.mapper;

import com.vo.CourseVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CourseMapper {
    List<CourseVO> selectCourseList(Integer categoryId);

    List<CourseVO> selectCourseDetail(Integer courseId);
}
