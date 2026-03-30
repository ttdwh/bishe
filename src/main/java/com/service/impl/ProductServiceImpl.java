package com.service.impl;
import com.entity.Product;
import com.entity.Course;
import com.mapper.ProductMapper;
import com.service.ProductService;
import com.service.CourseService;
import com.util.Result;
import com.vo.ProductVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private CourseService courseService;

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
    public Result<?> addProduct(Product product, Integer userId, String userRole) {
        // 验证逻辑
        if ("teacher".equals(userRole)) {
            // 教师添加商品必须绑定课程
            if (product.getCourseId() == null || product.getCourseId() <= 0) {
                return Result.error("教师添加商品必须绑定课程");
            }
            // 验证课程是否存在且属于该教师
            Result<?> courseResult = courseService.getCourseDetail(product.getCourseId());
            if (courseResult.getCode() != 200) {
                return Result.error("课程不存在");
            }
            Course course = (Course) courseResult.getData();
            if (!userId.equals(course.getTeacherId())) {
                return Result.error("只能绑定自己的课程");
            }
        }
        
        // 设置商品的teacherId
        if ("teacher".equals(userRole)) {
            product.setTeacherId(userId);
        }
        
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

    @Override
    public Result<?> getRelatedProducts(Integer courseId) {
        List<Product> products = productMapper.selectProductsByCourseId(courseId);
        return Result.success(products);
    }
}