package com.service.impl;

import com.entity.Cart;
import com.entity.Product;
import com.mapper.CartMapper;
import com.mapper.ProductMapper;
import com.service.CartService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartMapper cartMapper;

    @Autowired
    private ProductMapper productMapper;

    @Override
    public Result<?> getCartList(Integer studentId) {
        List<Cart> cartList = cartMapper.getCartByStudentId(studentId);
        
        List<Map<String, ? extends Serializable>> cartItemList = cartList.stream().map(cart -> {
            Product product = productMapper.selectProductById(cart.getProductId());
            return Map.of(
                "id", cart.getId(),
                "productId", cart.getProductId(),
                "name", product.getName(),
                "imageUrl", product.getImageUrl(),
                "price", product.getPrice(),
                "quantity", cart.getQuantity(),
                "stock", product.getStock(),
                "selected", false
            );
        }).collect(Collectors.toList());
        
        return Result.success(cartItemList);
    }

    @Override
    public Result<?> addToCart(Integer studentId, Integer productId, Integer quantity) {
        Cart existingCart = cartMapper.getCartItem(studentId, productId);
        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            cartMapper.updateQuantity(existingCart);
        } else {
            Cart cart = new Cart();
            cart.setStudentId(studentId);
            cart.setProductId(productId);
            cart.setQuantity(quantity);
            cartMapper.addToCart(cart);
        }
        return Result.success("添加到购物车成功");
    }

    @Override
    public Result<?> updateQuantity(Integer cartId, Integer quantity) {
        Cart cart = new Cart();
        cart.setId(cartId);
        cart.setQuantity(quantity);
        int result = cartMapper.updateQuantity(cart);
        if (result > 0) {
            return Result.success("更新成功");
        } else {
            return Result.error("更新失败");
        }
    }

    @Override
    public Result<?> deleteCartItem(Integer cartId) {
        int result = cartMapper.deleteCartItem(cartId);
        if (result > 0) {
            return Result.success("删除成功");
        } else {
            return Result.error("删除失败");
        }
    }

    @Override
    public Result<?> clearCart(Integer studentId) {
        int result = cartMapper.clearCart(studentId);
        if (result > 0) {
            return Result.success("清空购物车成功");
        } else {
            return Result.error("清空购物车失败");
        }
    }
}
