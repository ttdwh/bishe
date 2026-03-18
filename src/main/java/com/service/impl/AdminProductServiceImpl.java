package com.service.impl;

import com.entity.Product;
import com.entity.User;
import com.mapper.LoginMapper;
import com.mapper.ProductMapper;
import com.service.AdminProductService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员商品管理服务实现
 */
@Service
public class AdminProductServiceImpl implements AdminProductService {

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private LoginMapper loginMapper;

    @Override
    public Result<?> getAllProducts(Integer page, Integer pageSize, String keyword, Integer status) {
        // 计算偏移量
        Integer offset = (page - 1) * pageSize;

        // 查询商品列表
        List<Product> products = productMapper.getAllProducts(keyword, status, offset, pageSize);

        // 查询总数
        Integer total = productMapper.countAllProducts(keyword, status);

        // 构建返回数据
        List<Map<String, Object>> productList = new ArrayList<>();
        for (Product product : products) {
            Map<String, Object> productMap = this.buildProductMap(product);
            productList.add(productMap);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("list", productList);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);

        return Result.success(result);
    }

    @Override
    public Result<?> getProductDetail(Integer productId) {
        Product product = productMapper.selectProductById(productId);
        if (product == null) {
            return Result.error("商品不存在");
        }

        Map<String, Object> productMap = this.buildProductMap(product);
        return Result.success(productMap);
    }

    @Override
    @Transactional
    public Result<?> updateProductStatus(Integer productId, Integer status) {
        Product product = productMapper.selectProductById(productId);
        if (product == null) {
            return Result.error("商品不存在");
        }

        productMapper.updateProductStatus(productId, status);
        return Result.success(status == 1 ? "上架成功" : "下架成功");
    }

    @Override
    @Transactional
    public Result<?> deleteProduct(Integer productId) {
        Product product = productMapper.selectProductById(productId);
        if (product == null) {
            return Result.error("商品不存在");
        }

        productMapper.deleteProduct(productId);
        return Result.success("删除成功");
    }

    @Override
    public Result<?> getProductStatistics() {
        // 统计总商品数
        Integer totalProducts = productMapper.countAllProducts(null, null);

        // 统计上架商品数
        Integer onSaleProducts = productMapper.countAllProducts(null, 1);

        // 统计下架商品数
        Integer offSaleProducts = productMapper.countAllProducts(null, 0);

        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalProducts", totalProducts);
        statistics.put("onSaleProducts", onSaleProducts);
        statistics.put("offSaleProducts", offSaleProducts);

        return Result.success(statistics);
    }

    /**
     * 构建商品Map
     */
    private Map<String, Object> buildProductMap(Product product) {
        Map<String, Object> productMap = new HashMap<>();
        productMap.put("id", product.getId());
        productMap.put("name", product.getName());
        productMap.put("description", product.getDescription());
        productMap.put("price", product.getPrice());
        productMap.put("stock", product.getStock());
        productMap.put("imageUrl", product.getImageUrl());
        productMap.put("categoryId", product.getCategoryId());
        productMap.put("status", product.getStatus());
        productMap.put("sales", product.getSales());
        productMap.put("createTime", product.getCreatedAt());

        // 获取教师信息
        User teacher = loginMapper.getUserById(product.getTeacherId());
        if (teacher != null) {
            productMap.put("teacherId", teacher.getId());
            productMap.put("teacherName", teacher.getRealName());
        }

        return productMap;
    }
}
