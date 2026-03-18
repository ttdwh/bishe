package com.mapper;

import com.entity.Category;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CategoryMapper {

    @Select("SELECT * FROM category ORDER BY sort_order ASC")
    List<Category> getAllCategories();

    @Select("SELECT * FROM category WHERE id = #{id}")
    Category getCategoryById(Integer id);
}