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
    public Result<?> getTopSalesProducts(int topN, Integer categoryId) {
        List<Integer> topProductIds = redisUtils.getTopSalesProducts(topN);
        
        List<Product> products = new ArrayList<>();
        for (Integer productId : topProductIds) {
            Product product = productMapper.selectProductById(productId);
            if (product != null) {
                // 如果指定了分类ID，且商品分类不匹配，则跳过
                if (categoryId != null) {
                    // 检查商品分类是否直接匹配，或者是否是子分类
                    boolean isMatch = false;
                    
                    // 直接匹配
                    if (categoryId.equals(product.getCategoryId())) {
                        isMatch = true;
                    } else {
                        // 检查是否是子分类
                        // 书法的子分类：5（硬笔法）、6（软笔法）
                        if (categoryId == 2 && (product.getCategoryId() == 5 || product.getCategoryId() == 6)) {
                            isMatch = true;
                        }
                        // 绘画的子分类：3（国画）、4（油画）
                        if (categoryId == 1 && (product.getCategoryId() == 3 || product.getCategoryId() == 4)) {
                            isMatch = true;
                        }
                    }
                    
                    if (!isMatch) {
                        continue;
                    }
                }
                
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
    public Result<?> getTopSalesCourses(int topN, Integer categoryId) {
        List<Integer> topCourseIds = redisUtils.getTopSalesCourses(topN);
        
        List<Map<String, Object>> courses = new ArrayList<>();
        for (Integer courseId : topCourseIds) {
            Course course = courseMapper.getCourseById(courseId);
            if (course != null) {
                // 如果指定了分类ID，且课程分类不匹配，则跳过
                if (categoryId != null) {
                    // 检查课程分类是否直接匹配，或者是否是子分类
                    boolean isMatch = false;
                    
                    // 直接匹配
                    if (categoryId.equals(course.getCategoryId())) {
                        isMatch = true;
                    } else {
                        // 检查是否是子分类（需要查询数据库获取分类信息）
                        // 这里简化处理，假设分类表结构已知
                        // 书法的子分类：5（硬笔法）、6（软笔法）
                        if (categoryId == 2 && (course.getCategoryId() == 5 || course.getCategoryId() == 6)) {
                            isMatch = true;
                        }
                        // 绘画的子分类：3（国画）、4（油画）
                        if (categoryId == 1 && (course.getCategoryId() == 3 || course.getCategoryId() == 4)) {
                            isMatch = true;
                        }
                    }
                    
                    if (!isMatch) {
                        continue;
                    }
                }
                
                Map<String, Object> courseMap = new HashMap<>();
                courseMap.put("id", course.getId());
                courseMap.put("name", course.getTitle());
                courseMap.put("imageUrl", course.getCoverUrl());
                courseMap.put("price", course.getPrice());
                courseMap.put("description", course.getDescription());
                Double sales = redisUtils.getCourseSales(courseId);
                if (sales != null) {
                    courseMap.put("sales", sales.intValue());
                }
                courses.add(courseMap);
            }
        }
        
        return Result.success(courses);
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
