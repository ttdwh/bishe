package com.service;

import com.entity.Course;
import com.entity.Favorite;
import com.entity.Product;
import com.util.Result;

import java.util.List;
import java.util.Map;

public interface FavoriteService {
    /**
     * 添加收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型（product/course）
     * @return 结果
     */
    Result<?> addFavorite(Integer userId, Integer targetId, String targetType);

    /**
     * 取消收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 结果
     */
    Result<?> cancelFavorite(Integer userId, Integer targetId, String targetType);

    /**
     * 查询是否已收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否已收藏
     */
    Result<Boolean> isFavorited(Integer userId, Integer targetId, String targetType);

    /**
     * 获取用户收藏列表
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏列表
     */
    Result<List<Favorite>> getUserFavorites(Integer userId, String targetType);

    /**
     * 获取用户收藏数量
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏数量
     */
    Result<Integer> getUserFavoriteCount(Integer userId, String targetType);

    /**
     * 获取用户收藏的课程和商品列表
     * @param userId 用户ID
     * @return 包含课程和商品列表的Map
     */
    Result<Map<String, Object>> getUserFavoriteList(Integer userId);
}
