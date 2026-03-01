package com.service.impl;

import com.entity.CourseMaterial;
import com.entity.CourseSection;
import com.mapper.CourseMapper;
import com.service.CourseService;
import com.util.Result;
import com.vo.CourseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseMapper courseMapper;

    @Override
    public Result<?> getCourseList(Integer categoryId) {
        List<CourseVO> courseVOList = courseMapper.selectCourseList(categoryId);

        // 处理课程列表的重复数据（去重并聚合章节/资料）
        List<CourseVO> resultList = this.handleDuplicateCourseList(courseVOList);

        return Result.success(resultList);
    }

    @Override
    public Result<?> getCourseDetail(Integer courseId) {
        // 1. 查询返回列表（解决selectOne多行问题）
        List<CourseVO> courseVOList = courseMapper.selectCourseDetail(courseId);

        // 2. 空数据处理
        if (courseVOList == null || courseVOList.isEmpty()) {
            return Result.error("课程不存在");
        }

        // 3. 取第一条数据作为基础VO
        CourseVO resultVO = courseVOList.get(0);

        // 4. 聚合所有章节和资料（去重）
        List<CourseSection> allChapters = new ArrayList<>();
        List<CourseMaterial> allMaterials = new ArrayList<>();

        for (CourseVO vo : courseVOList) {
            // 收集章节
            if (vo.getCourseSectionList() != null && !vo.getCourseSectionList().isEmpty()) {
                allChapters.addAll(vo.getCourseSectionList());
            }
            // 收集资料
            if (vo.getCourseMaterialList() != null && !vo.getCourseMaterialList().isEmpty()) {
                allMaterials.addAll(vo.getCourseMaterialList());
            }
        }

        // 5. 去重并排序
        allChapters = allChapters.stream()
                .distinct()
                .sorted(Comparator.comparingInt(CourseSection::getSortOrder))
                .collect(Collectors.toList());

        allMaterials = allMaterials.stream()
                .distinct()
                .collect(Collectors.toList());

        // 6. 设置最终的章节和资料列表
        resultVO.setCourseSectionList(allChapters);
        resultVO.setCourseMaterialList(allMaterials);

        return Result.success(resultVO);
    }

    /**
     * 处理课程列表的重复数据
     */
    private List<CourseVO> handleDuplicateCourseList(List<CourseVO> originList) {
        if (originList == null || originList.isEmpty()) {
            return new ArrayList<>();
        }

        // 用课程ID去重
        return originList.stream()
                .collect(Collectors.groupingBy(vo -> vo.getCourse().getId()))
                .values()
                .stream()
                .map(group -> {
                    // 取分组第一条作为基础
                    CourseVO firstVO = group.get(0);

                    // 聚合当前分组的所有章节和资料
                    List<CourseSection> allChapters = new ArrayList<>();
                    List<CourseMaterial> allMaterials = new ArrayList<>();

                    for (CourseVO vo : group) {
                        if (vo.getCourseSectionList() != null) {
                            allChapters.addAll(vo.getCourseSectionList());
                        }
                        if (vo.getCourseMaterialList() != null) {
                            allMaterials.addAll(vo.getCourseMaterialList());
                        }
                    }

                    // 去重排序
                    firstVO.setCourseSectionList(
                            allChapters.stream().distinct().sorted(Comparator.comparingInt(CourseSection::getSortOrder)).collect(Collectors.toList())
                    );
                    firstVO.setCourseMaterialList(
                            allMaterials.stream().distinct().collect(Collectors.toList())
                    );

                    return firstVO;
                })
                .collect(Collectors.toList());
    }
}