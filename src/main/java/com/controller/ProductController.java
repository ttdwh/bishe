package com.controller;

import com.service.ProductService;
import com.util.Result;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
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
}
