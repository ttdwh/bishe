package com.controller;

import com.service.FavoriteService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Favorite")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    /**
     * 添加收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型（product/course）
     * @return 结果
     */
    @GetMapping("/add")
    public Result<?> addFavorite(@RequestParam Integer userId,
                                  @RequestParam Integer targetId,
                                  @RequestParam String targetType) {
        return favoriteService.addFavorite(userId, targetId, targetType);
    }

    /**
     * 取消收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 结果
     */
    @GetMapping("/cancel")
    public Result<?> cancelFavorite(@RequestParam Integer userId,
                                     @RequestParam Integer targetId,
                                     @RequestParam String targetType) {
        return favoriteService.cancelFavorite(userId, targetId, targetType);
    }

    /**
     * 查询是否已收藏
     * @param userId 用户ID
     * @param targetId 目标ID
     * @param targetType 目标类型
     * @return 是否已收藏
     */
    @GetMapping("/isFavorited")
    public Result<Boolean> isFavorited(@RequestParam Integer userId,
                                        @RequestParam Integer targetId,
                                        @RequestParam String targetType) {
        return favoriteService.isFavorited(userId, targetId, targetType);
    }

    /**
     * 获取用户收藏列表
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏列表
     */
    @GetMapping("/list")
    public Result<?> getUserFavorites(@RequestParam Integer userId,
                                       @RequestParam(required = false) String targetType) {
        return favoriteService.getUserFavorites(userId, targetType);
    }

    /**
     * 获取用户收藏数量
     * @param userId 用户ID
     * @param targetType 目标类型（可选）
     * @return 收藏数量
     */
    @GetMapping("/count")
    public Result<Integer> getUserFavoriteCount(@RequestParam Integer userId,
                                                 @RequestParam(required = false) String targetType) {
        return favoriteService.getUserFavoriteCount(userId, targetType);
    }

    /**
     * 获取用户收藏的课程和商品列表
     * @param userId 用户ID
     * @return 包含课程和商品列表的Map
     */
    @GetMapping("/list/detail")
    public Result<?> getUserFavoriteList(@RequestParam Integer userId) {
        return favoriteService.getUserFavoriteList(userId);
    }
}
