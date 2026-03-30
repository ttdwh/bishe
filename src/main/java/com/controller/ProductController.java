package com.controller;

import com.entity.Product;
import com.service.ProductService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
/**
 * 产品控制器
 */
@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    /**
     * 获取产品列表
     * @param categoryId 分类ID
     * @return
     */
    @GetMapping("getProductList")
    public Result<?> getProductList(@RequestParam(required = false) Integer categoryId){
        return productService.getProductList(categoryId);
    }
    /**
     * 获取产品详情
     * @param productId 产品ID
     * @return
     */
    @GetMapping("getProductDetail")
    public Result<?> getProductDetail(@RequestParam Integer productId){
        return productService.getProductDetail(productId);
    }
    
    /**
     * 根据教师ID获取商品列表
     * @param teacherId 教师ID
     * @return 商品列表
     */
    @GetMapping("getProductsByTeacherId")
    public Result<?> getProductsByTeacherId(@RequestParam Integer teacherId){
        return productService.getProductsByTeacherId(teacherId);
    }
    
    /**
     * 添加商品
     * @param product 商品信息
     * @return 操作结果
     */
    @PostMapping("addProduct")
    public Result<?> addProduct(@RequestBody Product product){
        // 这里需要从请求中获取用户信息
        // 假设通过某种方式获取到了userId和userRole
        Integer userId = 1; // 示例值，实际应从会话或token中获取
        String userRole = "admin"; // 示例值，实际应从会话或token中获取
        return productService.addProduct(product, userId, userRole);
    }
    
    /**
     * 更新商品
     * @param product 商品信息
     * @return 操作结果
     */
    @PostMapping("updateProduct")
    public Result<?> updateProduct(@RequestBody Product product){
        return productService.updateProduct(product);
    }
    
    /**
     * 删除商品
     * @param id 商品ID
     * @return 操作结果
     */
    @PostMapping("deleteProduct")
    public Result<?> deleteProduct(@RequestBody java.util.Map<String, Object> params){
        Integer id = (Integer) params.get("id");
        return productService.deleteProduct(id);
    }
    
    /**
     * 更新商品状态
     * @param id 商品ID
     * @param status 状态
     * @return 操作结果
     */
    @PostMapping("updateProductStatus")
    public Result<?> updateProductStatus(@RequestBody java.util.Map<String, Object> params){
        Integer id = (Integer) params.get("id");
        Integer status = (Integer) params.get("status");
        return productService.updateProductStatus(id, status);
    }
    
    /**
     * 根据课程ID获取相关商品
     * @param courseId 课程ID
     * @return 商品列表
     */
    @GetMapping("getRelatedProducts")
    public Result<?> getRelatedProducts(@RequestParam Integer courseId){
        return productService.getRelatedProducts(courseId);
    }
}
