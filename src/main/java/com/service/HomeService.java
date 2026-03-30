package com.service;

import com.util.Result;

import java.util.List;

public interface HomeService {
    /**
     * 获取首页轮播图
     * @return 轮播图列表
     */
    Result<?> getHomeBanners();

    /**
     * 获取商品销量排行榜
     * @param topN 前N名
     * @param categoryId 分类ID，可选参数
     * @return 商品列表
     */
    Result<?> getTopSalesProducts(int topN, Integer categoryId);

    /**
     * 获取课程销量排行榜
     * @param topN 前N名
     * @param categoryId 分类ID，可选参数
     * @return 课程列表
     */
    Result<?> getTopSalesCourses(int topN, Integer categoryId);

    /**
     * 搜索商品和课程
     * @param keyword 搜索关键词
     * @param userId 用户ID
     * @return 搜索结果
     */
    Result<?> search(String keyword, Integer userId);

    /**
     * 获取用户搜索历史
     * @param userId 用户ID
     * @return 搜索历史列表
     */
    Result<?> getSearchHistory(Integer userId);

    /**
     * 清空用户搜索历史
     * @param userId 用户ID
     * @return 操作结果
     */
    Result<?> clearSearchHistory(Integer userId);

    /**
     * 获取热门搜索词
     * @param topN 前N名
     * @return 热门搜索词列表
     */
    Result<?> getHotSearch(int topN);
}
