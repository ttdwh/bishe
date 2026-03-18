package com.service;

import com.util.Result;

/**
 * 管理员商品管理服务
 */
public interface AdminProductService {

    /**
     * 获取商品列表
     * @param page 页码
     * @param pageSize 每页大小
     * @param keyword 搜索关键词
     * @param status 状态（0-下架，1-上架）
     * @return 商品列表
     */
    Result<?> getAllProducts(Integer page, Integer pageSize, String keyword, Integer status);

    /**
     * 获取商品详情
     * @param productId 商品ID
     * @return 商品详情
     */
    Result<?> getProductDetail(Integer productId);

    /**
     * 更新商品状态
     * @param productId 商品ID
     * @param status 状态（0-下架，1-上架）
     * @return 更新结果
     */
    Result<?> updateProductStatus(Integer productId, Integer status);

    /**
     * 删除商品
     * @param productId 商品ID
     * @return 删除结果
     */
    Result<?> deleteProduct(Integer productId);

    /**
     * 获取商品统计信息
     * @return 统计信息
     */
    Result<?> getProductStatistics();
}
