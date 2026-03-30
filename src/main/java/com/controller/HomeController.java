package com.controller;

import com.service.HomeService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Home")
public class HomeController {

    @Autowired
    private HomeService homeService;

    /**
     * 获取首页轮播图
     * @return 轮播图列表
     */
    @GetMapping("/banners")
    public Result<?> getHomeBanners() {
        return homeService.getHomeBanners();
    }

    /**
     * 获取商品销量排行榜
     * @param topN 前N名，默认10
     * @param categoryId 分类ID，可选参数
     * @return 商品列表
     */
    @GetMapping("/topSales")
    public Result<?> getTopSalesProducts(
            @RequestParam(defaultValue = "10") int topN,
            @RequestParam(required = false) Integer categoryId) {
        return homeService.getTopSalesProducts(topN, categoryId);
    }

    /**
     * 获取课程销量排行榜
     * @param topN 前N名，默认10
     * @param categoryId 分类ID，可选参数
     * @return 课程列表
     */
    @GetMapping("/topSalesCourses")
    public Result<?> getTopSalesCourses(
            @RequestParam(defaultValue = "10") int topN,
            @RequestParam(required = false) Integer categoryId) {
        return homeService.getTopSalesCourses(topN, categoryId);
    }

    /**
     * 搜索商品和课程
     * @param keyword 搜索关键词
     * @param userId 用户ID
     * @return 搜索结果
     */
    @GetMapping("/search")
    public Result<?> search(@RequestParam String keyword, @RequestParam(required = false) Integer userId) {
        return homeService.search(keyword, userId);
    }

    /**
     * 获取用户搜索历史
     * @param userId 用户ID
     * @return 搜索历史列表
     */
    @GetMapping("/searchHistory")
    public Result<?> getSearchHistory(@RequestParam(required = false) Integer userId) {
        return homeService.getSearchHistory(userId);
    }

    /**
     * 清空用户搜索历史
     * @param userId 用户ID
     * @return 操作结果
     */
    @DeleteMapping("/searchHistory")
    public Result<?> clearSearchHistoryDelete(@RequestParam(required = false) Integer userId) {
        return homeService.clearSearchHistory(userId);
    }

    /**
     * 清空用户搜索历史（POST方式）
     * @param userId 用户ID
     * @return 操作结果
     */
    @PostMapping("/clearSearchHistory")
    public Result<?> clearSearchHistoryPost(@RequestParam(required = false) Integer userId) {
        return homeService.clearSearchHistory(userId);
    }

    /**
     * 获取热门搜索词
     * @param topN 前N名，默认10
     * @return 热门搜索词列表
     */
    @GetMapping("/hotSearch")
    public Result<?> getHotSearch(@RequestParam(defaultValue = "10") int topN) {
        return homeService.getHotSearch(topN);
    }
}
