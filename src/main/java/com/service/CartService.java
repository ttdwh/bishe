package com.service;

import com.entity.Cart;
import com.entity.Product;
import com.util.Result;

import java.util.List;

public interface CartService {
    Result<?> getCartList(Integer studentId);

    Result<?> addToCart(Integer studentId, Integer productId, Integer quantity);

    Result<?> updateQuantity(Integer cartId, Integer quantity);

    Result<?> deleteCartItem(Integer cartId);

    Result<?> clearCart(Integer studentId);
}
