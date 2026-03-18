package com.mapper;

import com.entity.Course;
import com.entity.Favorite;
import com.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
@Mapper
public interface FavoriteMapper {
    /**
     * 添加收藏
     * @param favorite 收藏信息
     * @return 影响行数
     */
    int insert(Favorite favorite);

    /**
     * 取消收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 影响行数
     */
    int delete(@Param("userId") Integer userId, @Param("targetId") Integer targetId, @Param("targetType") String targetType);

    /**
     * 查询是否已收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 收藏记录
     */
    Favorite selectByUserAndTarget(@Param("userId") Integer userId, @Param("targetId") Integer targetId, @Param("targetType") String targetType);

    /**
     * 获取用户收藏列表
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏列表
     */
    List<Favorite> selectByUserId(@Param("userId") Integer userId, @Param("targetType") String targetType);

    /**
     * 获取用户收藏数量
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏数量
     */
    int countByUserId(@Param("userId") Integer userId, @Param("targetType") String targetType);

    /**
     * 获取用户收藏的课程列表
     * @param userId 用户ID
     * @return 课程列表
     */
    List<Course> selectFavoriteCourses(@Param("userId") Integer userId);

    /**
     * 获取用户收藏的商品列表
     * @param userId 用户ID
     * @return 商品列表
     */
    List<Product> selectFavoriteProducts(@Param("userId") Integer userId);
}
