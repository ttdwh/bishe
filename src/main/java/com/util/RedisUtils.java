package com.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Redis工具类
 */
@Slf4j
@Component
public class RedisUtils {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    // 商品销量排行榜key
    private static final String PRODUCT_SALES_RANKING_KEY = "product:sales:ranking";
    
    // 课程销量排行榜key
    private static final String COURSE_SALES_RANKING_KEY = "course:sales:ranking";
    
    // 首页轮播图key
    private static final String HOME_BANNER_KEY = "home:banner:top3";
    
    // 搜索相关key
    private static final String SEARCH_HISTORY_PREFIX = "search:history:";
    private static final String SEARCH_HOTNESS_KEY = "search:hotness";
    private static final int SEARCH_HISTORY_MAX_SIZE = 10;

    // ==================== 通用字符串操作 ====================

    /**
     * 设置字符串值
     * @param key 键
     * @param value 值
     */
    public void set(String key, String value) {
        stringRedisTemplate.opsForValue().set(key, value);
        log.debug("设置Redis键值：key={}, value={}", key, value);
    }

    /**
     * 设置字符串值（带过期时间）
     * @param key 键
     * @param value 值
     * @param expire 过期时间
     * @param timeUnit 时间单位
     */
    public void set(String key, String value, long expire, TimeUnit timeUnit) {
        stringRedisTemplate.opsForValue().set(key, value, expire, timeUnit);
        log.debug("设置Redis键值（带过期时间）：key={}, value={}, expire={}, timeUnit={}", key, value, expire, timeUnit);
    }

    /**
     * 获取字符串值
     * @param key 键
     * @return 值
     */
    public String get(String key) {
        String value = stringRedisTemplate.opsForValue().get(key);
        log.debug("获取Redis键值：key={}, value={}", key, value);
        return value;
    }

    /**
     * 删除键
     * @param key 键
     * @return 是否删除成功
     */
    public boolean delete(String key) {
        boolean result = stringRedisTemplate.delete(key);
        log.debug("删除Redis键：key={}, result={}", key, result);
        return result;
    }

    /**
     * 批量删除键
     * @param keys 键列表
     * @return 删除成功的数量
     */
    public long delete(List<String> keys) {
        long result = stringRedisTemplate.delete(keys);
        log.debug("批量删除Redis键：keys={}, result={}", keys, result);
        return result;
    }

    /**
     * 检查键是否存在
     * @param key 键
     * @return 是否存在
     */
    public boolean exists(String key) {
        Boolean result = stringRedisTemplate.hasKey(key);
        log.debug("检查Redis键是否存在：key={}, result={}", key, result);
        return result != null && result;
    }

    /**
     * 设置键的过期时间
     * @param key 键
     * @param expire 过期时间
     * @param timeUnit 时间单位
     * @return 是否设置成功
     */
    public boolean expire(String key, long expire, TimeUnit timeUnit) {
        Boolean result = stringRedisTemplate.expire(key, expire, timeUnit);
        log.debug("设置Redis键过期时间：key={}, expire={}, timeUnit={}, result={}", key, expire, timeUnit, result);
        return result != null && result;
    }

    // ==================== 通用列表操作 ====================

    /**
     * 向列表尾部添加元素
     * @param key 键
     * @param values 值列表
     * @return 添加的元素个数
     */
    public Long rightPushAll(String key, List<String> values) {
        Long result = stringRedisTemplate.opsForList().rightPushAll(key, values);
        log.debug("向Redis列表尾部添加元素：key={}, values={}, result={}", key, values, result);
        return result;
    }

    /**
     * 获取列表指定范围的元素
     * @param key 键
     * @param start 开始索引
     * @param end 结束索引
     * @return 元素列表
     */
    public List<String> range(String key, long start, long end) {
        List<String> result = stringRedisTemplate.opsForList().range(key, start, end);
        log.debug("获取Redis列表元素：key={}, start={}, end={}, result={}", key, start, end, result);
        return result;
    }

    /**
     * 获取列表长度
     * @param key 键
     * @return 列表长度
     */
    public Long size(String key) {
        Long result = stringRedisTemplate.opsForList().size(key);
        log.debug("获取Redis列表长度：key={}, result={}", key, result);
        return result;
    }

    // ==================== 通用哈希操作 ====================

    /**
     * 设置哈希字段值
     * @param key 键
     * @param field 字段
     * @param value 值
     */
    public void hSet(String key, String field, String value) {
        stringRedisTemplate.opsForHash().put(key, field, value);
        log.debug("设置Redis哈希字段值：key={}, field={}, value={}", key, field, value);
    }

    /**
     * 获取哈希字段值
     * @param key 键
     * @param field 字段
     * @return 值
     */
    public String hGet(String key, String field) {
        Object value = stringRedisTemplate.opsForHash().get(key, field);
        log.debug("获取Redis哈希字段值：key={}, field={}, value={}", key, field, value);
        return value != null ? value.toString() : null;
    }

    /**
     * 获取哈希所有字段和值
     * @param key 键
     * @return 字段值映射
     */
    public Map<Object, Object> hGetAll(String key) {
        Map<Object, Object> result = stringRedisTemplate.opsForHash().entries(key);
        log.debug("获取Redis哈希所有字段和值：key={}, result={}", key, result);
        return result;
    }

    /**
     * 删除哈希字段
     * @param key 键
     * @param fields 字段列表
     * @return 删除的字段个数
     */
    public Long hDelete(String key, Object... fields) {
        Long result = stringRedisTemplate.opsForHash().delete(key, fields);
        log.debug("删除Redis哈希字段：key={}, fields={}, result={}", key, fields, result);
        return result;
    }

    // ==================== 通用有序集合操作 ====================

    /**
     * 增加有序集合成员分数
     * @param key 键
     * @param member 成员
     * @param score 分数增量
     * @return 新分数
     */
    public Double incrementScore(String key, String member, double score) {
        log.info("开始增加Redis有序集合成员分数：key={}, member={}, score={}", key, member, score);
        Double result = stringRedisTemplate.opsForZSet().incrementScore(key, member, score);
        log.info("增加Redis有序集合成员分数结果：key={}, member={}, score={}, result={}", key, member, score, result);
        return result;
    }

    /**
     * 获取有序集合成员分数
     * @param key 键
     * @param member 成员
     * @return 分数
     */
    public Double getScore(String key, String member) {
        Double result = stringRedisTemplate.opsForZSet().score(key, member);
        log.debug("获取Redis有序集合成员分数：key={}, member={}, result={}", key, member, result);
        return result;
    }

    /**
     * 获取有序集合指定范围的成员（按分数降序）
     * @param key 键
     * @param start 开始索引
     * @param end 结束索引
     * @return 成员集合
     */
    public Set<String> reverseRange(String key, long start, long end) {
        Set<String> result = stringRedisTemplate.opsForZSet().reverseRange(key, start, end);
        log.debug("获取Redis有序集合成员（按分数降序）：key={}, start={}, end={}, result={}", key, start, end, result);
        return result;
    }

    // ==================== 业务相关操作 ====================

    /**
     * 增加商品销量
     * @param productId 商品ID
     * @param quantity 销量
     */
    public void incrementProductSales(Integer productId, Integer quantity) {
        incrementScore(PRODUCT_SALES_RANKING_KEY, String.valueOf(productId), quantity);
        log.info("商品销量增加：productId={}, quantity={}", productId, quantity);
    }

    /**
     * 获取商品销量排行榜前N名
     * @param topN 前N名
     * @return 商品ID列表（按销量降序）
     */
    public List<Integer> getTopSalesProducts(int topN) {
        Set<String> topProducts = reverseRange(PRODUCT_SALES_RANKING_KEY, 0, topN - 1);
        if (topProducts == null || topProducts.isEmpty()) {
            return List.of();
        }
        return topProducts.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    /**
     * 获取商品销量
     * @param productId 商品ID
     * @return 销量
     */
    public Double getProductSales(Integer productId) {
        return getScore(PRODUCT_SALES_RANKING_KEY, String.valueOf(productId));
    }

    /**
     * 设置首页轮播图前三名
     * @param productIds 商品ID列表
     */
    public void setHomeBannerTop3(List<Integer> productIds) {
        delete(HOME_BANNER_KEY);
        rightPushAll(HOME_BANNER_KEY, 
                productIds.stream().map(String::valueOf).collect(Collectors.toList()));
        log.info("设置首页轮播图前三名：{}", productIds);
    }

    /**
     * 获取首页轮播图前三名
     * @return 商品ID列表
     */
    public List<Integer> getHomeBannerTop3() {
        List<String> productIds = range(HOME_BANNER_KEY, 0, 2);
        if (productIds == null || productIds.isEmpty()) {
            return List.of();
        }
        return productIds.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    /**
     * 清空商品销量排行榜
     */
    public void clearProductSalesRanking() {
        delete(PRODUCT_SALES_RANKING_KEY);
        log.info("清空商品销量排行榜");
    }
    
    /**
     * 增加课程销量
     * @param courseId 课程ID
     * @param quantity 销量
     */
    public void incrementCourseSales(Integer courseId, Integer quantity) {
        log.info("开始增加课程销量：courseId={}, quantity={}", courseId, quantity);
        log.info("使用的Redis键：{}", COURSE_SALES_RANKING_KEY);
        Double result = incrementScore(COURSE_SALES_RANKING_KEY, String.valueOf(courseId), quantity);
        log.info("增加课程销量结果：courseId={}, quantity={}, result={}", courseId, quantity, result);
        log.info("课程销量增加：courseId={}, quantity={}", courseId, quantity);
    }
    
    /**
     * 获取课程销量排行榜前N名
     * @param topN 前N名
     * @return 课程ID列表（按销量降序）
     */
    public List<Integer> getTopSalesCourses(int topN) {
        Set<String> topCourses = reverseRange(COURSE_SALES_RANKING_KEY, 0, topN - 1);
        if (topCourses == null || topCourses.isEmpty()) {
            return List.of();
        }
        return topCourses.stream()
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }
    
    /**
     * 获取课程销量
     * @param courseId 课程ID
     * @return 销量
     */
    public Double getCourseSales(Integer courseId) {
        return getScore(COURSE_SALES_RANKING_KEY, String.valueOf(courseId));
    }
    
    /**
     * 清空课程销量排行榜
     */
    public void clearCourseSalesRanking() {
        delete(COURSE_SALES_RANKING_KEY);
        log.info("清空课程销量排行榜");
    }

    /**
     * 清空首页轮播图
     */
    public void clearHomeBanner() {
        delete(HOME_BANNER_KEY);
        log.info("清空首页轮播图");
    }

    // ==================== 搜索相关操作 ====================

    /**
     * 添加搜索历史
     * @param userId 用户ID
     * @param keyword 搜索关键词
     */
    public void addSearchHistory(Integer userId, String keyword) {
        if (userId == null || keyword == null || keyword.trim().isEmpty()) {
            return;
        }
        String key = SEARCH_HISTORY_PREFIX + userId;
        // 移除已存在的相同关键词
        stringRedisTemplate.opsForList().remove(key, 0, keyword);
        // 添加到列表头部
        stringRedisTemplate.opsForList().leftPush(key, keyword);
        // 限制列表长度
        stringRedisTemplate.opsForList().trim(key, 0, SEARCH_HISTORY_MAX_SIZE - 1);
        log.debug("添加搜索历史：userId={}, keyword={}", userId, keyword);
    }

    /**
     * 获取搜索历史
     * @param userId 用户ID
     * @return 搜索历史列表
     */
    public List<String> getSearchHistory(Integer userId) {
        if (userId == null) {
            return null;
        }
        String key = SEARCH_HISTORY_PREFIX + userId;
        List<String> history = stringRedisTemplate.opsForList().range(key, 0, -1);
        log.debug("获取搜索历史：userId={}, history={}", userId, history);
        return history;
    }

    /**
     * 清空搜索历史
     * @param userId 用户ID
     */
    public void clearSearchHistory(Integer userId) {
        if (userId == null) {
            return;
        }
        String key = SEARCH_HISTORY_PREFIX + userId;
        delete(key);
        log.info("清空搜索历史：userId={}", userId);
    }

    /**
     * 增加搜索词热度
     * @param keyword 搜索关键词
     */
    public void incrementSearchKeywordHotness(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }
        stringRedisTemplate.opsForZSet().incrementScore(SEARCH_HOTNESS_KEY, keyword, 1);
        log.debug("增加搜索词热度：keyword={}", keyword);
    }

    /**
     * 获取热门搜索词
     * @param topN 前N名
     * @return 热门搜索词列表
     */
    public List<String> getHotSearchKeywords(int topN) {
        Set<String> keywords = stringRedisTemplate.opsForZSet().reverseRange(SEARCH_HOTNESS_KEY, 0, topN - 1);
        List<String> hotKeywords = keywords != null ? keywords.stream().collect(Collectors.toList()) : null;
        log.debug("获取热门搜索词：topN={}, keywords={}", topN, hotKeywords);
        return hotKeywords;
    }

    /**
     * 清空热门搜索词
     */
    public void clearHotSearchKeywords() {
        delete(SEARCH_HOTNESS_KEY);
        log.info("清空热门搜索词");
    }
}
