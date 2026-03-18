package com.service;

import com.entity.Product;
import com.util.Result;

public interface ProductService {
    /**
     * 按分类查询商品列表（上架状态），聚合商品图片列表
     * @param categoryId 分类ID（null则查询全部上架商品）
     * @return 聚合后的商品列表
     */
    Result<?> getProductList(Integer categoryId);

    Result<?> getProductDetail(Integer productId);
    
    /**
     * 根据教师ID查询商品列表
     * @param teacherId 教师ID
     * @return 商品列表
     */
    Result<?> getProductsByTeacherId(Integer teacherId);
    
    /**
     * 添加商品
     * @param product 商品信息
     * @return 操作结果
     */
    Result<?> addProduct(Product product);
    
    /**
     * 更新商品
     * @param product 商品信息
     * @return 操作结果
     */
    Result<?> updateProduct(Product product);
    
    /**
     * 删除商品
     * @param id 商品ID
     * @return 操作结果
     */
    Result<?> deleteProduct(Integer id);
    
    /**
     * 更新商品状态
     * @param id 商品ID
     * @param status 状态
     * @return 操作结果
     */
    Result<?> updateProductStatus(Integer id, Integer status);
}
