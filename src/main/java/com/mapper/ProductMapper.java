package com.mapper;

import com.vo.ProductVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper {
    /**
     * 按分类查询商品列表（上架状态），聚合商品图片列表
     * @param categoryId 分类ID（null则查询全部上架商品）
     * @return 聚合后的商品列表
     */
    List<ProductVO> selectProductList(Integer categoryId);
    /**
     * 查询商品详情（上架状态），聚合所有图片
     */
    ProductVO selectProductDetail(Integer productId);
}
