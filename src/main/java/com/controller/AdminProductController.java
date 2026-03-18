package com.controller;

import com.entity.Product;
import com.entity.User;
import com.mapper.LoginMapper;
import com.mapper.ProductMapper;
import com.service.AdminProductService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 管理员商品管理控制器
 */
@RestController
@RequestMapping("admin/product")
public class AdminProductController {

    @Autowired
    private AdminProductService adminProductService;

    /**
     * 获取商品列表
     */
    @GetMapping("getAllProducts")
    public Result<?> getAllProducts(@RequestParam(defaultValue = "1") Integer page,
                                   @RequestParam(defaultValue = "10") Integer pageSize,
                                   @RequestParam(required = false) String keyword,
                                   @RequestParam(required = false) Integer status) {
        return adminProductService.getAllProducts(page, pageSize, keyword, status);
    }

    /**
     * 获取商品详情
     */
    @GetMapping("getProductDetail")
    public Result<?> getProductDetail(@RequestParam Integer productId) {
        return adminProductService.getProductDetail(productId);
    }

    /**
     * 更新商品状态（上架/下架）
     */
    @PostMapping("updateProductStatus")
    public Result<?> updateProductStatus(@RequestBody Map<String, Object> params) {
        Integer productId = (Integer) params.get("productId");
        Integer status = (Integer) params.get("status");
        if (productId == null || status == null) {
            return Result.error("参数不能为空");
        }
        return adminProductService.updateProductStatus(productId, status);
    }

    /**
     * 删除商品
     */
    @PostMapping("deleteProduct")
    public Result<?> deleteProduct(@RequestBody Map<String, Object> params) {
        Integer productId = (Integer) params.get("productId");
        if (productId == null) {
            return Result.error("商品ID不能为空");
        }
        return adminProductService.deleteProduct(productId);
    }

    /**
     * 获取商品统计信息
     */
    @GetMapping("getProductStatistics")
    public Result<?> getProductStatistics() {
        return adminProductService.getProductStatistics();
    }
}
