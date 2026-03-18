package com.service.impl;
import com.entity.Product;
import com.mapper.ProductMapper;
import com.service.ProductService;
import com.util.Result;
import com.vo.ProductVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    /**
     * 按分类查询商品列表（上架状态），聚合商品图片列表
     * @param categoryId 分类ID（null则查询全部上架商品）
     * @return 聚合后的商品列表
     */
    @Override
    public Result<?> getProductList(Integer categoryId) {
        // 1. 查询分类下商品（含图片，一对多会产生重复主数据）
        List<ProductVO> productVOList = productMapper.selectProductList(categoryId);
        // 3. 返回结果
        return Result.success(productVOList);
    }
    /**
     * 按商品ID查询商品详情
     * @param productId 商品ID
     * @return 商品详情
     */
    @Override
    public Result<?> getProductDetail(Integer productId) {
        ProductVO productVO = productMapper.selectProductDetail(productId);
        return Result.success(productVO);
    }

    @Override
    public Result<?> getProductsByTeacherId(Integer teacherId) {
        List<Product> products = productMapper.selectProductsByTeacherId(teacherId);
        return Result.success(products);
    }

    @Override
    public Result<?> addProduct(Product product) {
        int result = productMapper.insertProduct(product);
        if (result > 0) {
            return Result.success("商品添加成功");
        } else {
            return Result.error("商品添加失败");
        }
    }

    @Override
    public Result<?> updateProduct(Product product) {
        int result = productMapper.updateProduct(product);
        if (result > 0) {
            return Result.success("商品更新成功");
        } else {
            return Result.error("商品更新失败");
        }
    }

    @Override
    public Result<?> deleteProduct(Integer id) {
        int result = productMapper.deleteProduct(id);
        if (result > 0) {
            return Result.success("商品删除成功");
        } else {
            return Result.error("商品删除失败");
        }
    }

    @Override
    public Result<?> updateProductStatus(Integer id, Integer status) {
        int result = productMapper.updateProductStatus(id, status);
        if (result > 0) {
            return Result.success("商品状态更新成功");
        } else {
            return Result.error("商品状态更新失败");
        }
    }
}