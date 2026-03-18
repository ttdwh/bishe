package com.service.impl;

import com.entity.Course;
import com.entity.Product;
import com.mapper.CourseMapper;
import com.mapper.ProductMapper;
import com.service.HomeService;
import com.util.RedisUtils;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HomeServiceImpl implements HomeService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CourseMapper courseMapper;

    @Autowired
    private RedisUtils redisUtils;

    @Override
    public Result<?> getHomeBanners() {
        List<Integer> topProductIds = redisUtils.getHomeBannerTop3();
        
        if (topProductIds.isEmpty()) {
            topProductIds = redisUtils.getTopSalesProducts(3);
            if (!topProductIds.isEmpty()) {
                redisUtils.setHomeBannerTop3(topProductIds);
            }
        }
        
        List<Map<String, Object>> banners = new ArrayList<>();
        for (Integer productId : topProductIds) {
            Product product = productMapper.selectProductById(productId);
            if (product != null) {
                Map<String, Object> banner = new HashMap<>();
                banner.put("id", product.getId());
                banner.put("imageUrl", product.getImageUrl());
                banner.put("link", "/pages/student/ProductDetail?productId=" + productId);
                banners.add(banner);
            }
        }
        
        return Result.success(banners);
    }

    @Override
    public Result<?> getTopSalesProducts(int topN) {
        List<Integer> topProductIds = redisUtils.getTopSalesProducts(topN);
        
        List<Product> products = new ArrayList<>();
        for (Integer productId : topProductIds) {
            Product product = productMapper.selectProductById(productId);
            if (product != null) {
                Double sales = redisUtils.getProductSales(productId);
                if (sales != null) {
                    product.setSales(sales.intValue());
                }
                products.add(product);
            }
        }
        
        return Result.success(products);
    }

    @Override
    public Result<?> search(String keyword, Integer userId) {
        // 记录搜索历史
        if (userId != null && keyword != null && !keyword.trim().isEmpty()) {
            redisUtils.addSearchHistory(userId, keyword);
            // 增加搜索词热度
            redisUtils.incrementSearchKeywordHotness(keyword);
        }

        Map<String, Object> result = new HashMap<>();

        // 搜索商品
        List<Product> products = productMapper.searchProducts(keyword);
        result.put("products", products);

        // 搜索课程
        List<Course> courses = courseMapper.searchCourses(keyword);
        result.put("courses", courses);

        return Result.success(result);
    }

    @Override
    public Result<?> getSearchHistory(Integer userId) {
        if (userId == null) {
            return Result.success(new ArrayList<String>());
        }
        List<String> history = redisUtils.getSearchHistory(userId);
        return Result.success(history);
    }

    @Override
    public Result<?> clearSearchHistory(Integer userId) {
        if (userId != null) {
            redisUtils.clearSearchHistory(userId);
        }
        return Result.success();
    }

    @Override
    public Result<?> getHotSearch(int topN) {
        List<String> hotKeywords = redisUtils.getHotSearchKeywords(topN);
        return Result.success(hotKeywords);
    }
}
