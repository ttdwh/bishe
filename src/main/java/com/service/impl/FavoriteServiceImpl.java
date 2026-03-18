package com.service.impl;

import com.entity.Course;
import com.entity.Favorite;
import com.entity.Product;
import com.mapper.FavoriteMapper;
import com.service.FavoriteService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Override
    public Result<?> addFavorite(Integer userId, Integer targetId, String targetType) {
        Favorite existing = favoriteMapper.selectByUserAndTarget(userId, targetId, targetType);
        if (existing != null) {
            return Result.success("已收藏");
        }

        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setTargetId(targetId);
        favorite.setTargetType(targetType);

        int result = favoriteMapper.insert(favorite);
        if (result > 0) {
            return Result.success("收藏成功");
        } else {
            return Result.error("收藏失败");
        }
    }

    @Override
    public Result<?> cancelFavorite(Integer userId, Integer targetId, String targetType) {
        int result = favoriteMapper.delete(userId, targetId, targetType);
        if (result > 0) {
            return Result.success("取消收藏成功");
        } else {
            return Result.error("取消收藏失败");
        }
    }

    @Override
    public Result<Boolean> isFavorited(Integer userId, Integer targetId, String targetType) {
        Favorite favorite = favoriteMapper.selectByUserAndTarget(userId, targetId, targetType);
        return Result.success(favorite != null);
    }

    @Override
    public Result<List<Favorite>> getUserFavorites(Integer userId, String targetType) {
        List<Favorite> favorites = favoriteMapper.selectByUserId(userId, targetType);
        return Result.success(favorites);
    }

    @Override
    public Result<Integer> getUserFavoriteCount(Integer userId, String targetType) {
        int count = favoriteMapper.countByUserId(userId, targetType);
        return Result.success(count);
    }

    @Override
    public Result<Map<String, Object>> getUserFavoriteList(Integer userId) {
        List<Course> courses = favoriteMapper.selectFavoriteCourses(userId);
        List<Product> products = favoriteMapper.selectFavoriteProducts(userId);
        
        Map<String, Object> result = new HashMap<>();
        result.put("courses", courses);
        result.put("products", products);
        
        return Result.success(result);
    }
}
