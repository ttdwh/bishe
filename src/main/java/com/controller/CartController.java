package com.controller;

import com.service.CartService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("getCartList")
    public Result<?> getCartList(@RequestParam Integer studentId) {
        return cartService.getCartList(studentId);
    }

    @PostMapping("addToCart")
    public Result<?> addToCart(@RequestBody Map<String, Object> params) {
        Integer studentId = (Integer) params.get("studentId");
        Integer productId = (Integer) params.get("productId");
        Integer quantity = (Integer) params.get("quantity");
        return cartService.addToCart(studentId, productId, quantity);
    }

    @PostMapping("updateQuantity")
    public Result<?> updateQuantity(@RequestBody Map<String, Object> params) {
        Integer cartId = (Integer) params.get("cartId");
        Integer quantity = (Integer) params.get("quantity");
        return cartService.updateQuantity(cartId, quantity);
    }

    @PostMapping("deleteCartItem")
    public Result<?> deleteCartItem(@RequestBody Map<String, Object> params) {
        Integer cartId = (Integer) params.get("cartId");
        return cartService.deleteCartItem(cartId);
    }

    @PostMapping("clearCart")
    public Result<?> clearCart(@RequestBody Map<String, Object> params) {
        Integer studentId = (Integer) params.get("studentId");
        return cartService.clearCart(studentId);
    }
}
