package com.service;

import com.util.Result;

public interface ProductService {
    Result<?> getProductList(Integer categoryId);

    Result<?> getProductDetail(Integer productId);
}
