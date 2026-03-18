package com.service;

import com.entity.Order;
import com.util.Result;

import java.util.List;
import java.util.Map;

public interface OrderService {
    Result<?> submitOrder(Map<String, Object> params);
    Result<?> getOrdersByStudentId(Integer studentId);
    Result<?> getOrderDetail(Integer orderId);
    Result<?> payOrder(Integer orderId);
    Result<?> shipOrder(Integer orderId);
    Result<?> confirmReceipt(Integer orderId);
    Result<?> studentConfirmReceipt(Integer orderId);
    Result<?> cancelOrder(Integer orderId);
    Result<?> getProductOrdersByTeacherId(Integer teacherId);
    Map<String, Object> getOrderByIdForPay(Integer orderId);
    void updateOrderStatusByOrderNo(String orderNo, Integer status);
    void updateByOrderNo(Order order);
    Order getOrderByOrderNo(String orderNo);
}
