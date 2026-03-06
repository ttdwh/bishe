package com.service.impl;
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

    @Override
    public Result<?> getProductDetail(Integer productId) {
        ProductVO productVO = productMapper.selectProductDetail(productId);
        return Result.success(productVO);
    }
}