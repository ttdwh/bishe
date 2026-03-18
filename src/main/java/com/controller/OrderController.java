package com.controller;

import com.service.OrderService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("submitOrder")
    public Result<?> submitOrder(@RequestBody Map<String, Object> params) {
        return orderService.submitOrder(params);
    }

    @GetMapping("getOrdersByStudentId")
    public Result<?> getOrdersByStudentId(@RequestParam Integer studentId) {
        System.out.println("获取订单中");
        return orderService.getOrdersByStudentId(studentId);
    }

    @GetMapping("getOrderDetail")
    public Result<?> getOrderDetail(@RequestParam Integer orderId) {
        return orderService.getOrderDetail(orderId);
    }

    @PostMapping("pay")
    public Result<?> payOrder(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        if (orderId == null) {
            return Result.error("订单ID不能为空");
        }
        return orderService.payOrder(orderId);
    }
    
    @PostMapping("ship")
    public Result<?> shipOrder(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        if (orderId == null) {
            return Result.error("订单ID不能为空");
        }
        return orderService.shipOrder(orderId);
    }
    
    @PostMapping("confirmReceipt")
    public Result<?> confirmReceipt(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        if (orderId == null) {
            return Result.error("订单ID不能为空");
        }
        return orderService.confirmReceipt(orderId);
    }
    
    @PostMapping("studentConfirmReceipt")
    public Result<?> studentConfirmReceipt(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        if (orderId == null) {
            return Result.error("订单ID不能为空");
        }
        return orderService.studentConfirmReceipt(orderId);
    }
    
    @PostMapping("cancel")
    public Result<?> cancelOrder(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        if (orderId == null) {
            return Result.error("订单ID不能为空");
        }
        return orderService.cancelOrder(orderId);
    }
    
    @GetMapping("getProductOrdersByTeacherId")
    public Result<?> getProductOrdersByTeacherId(@RequestParam Integer teacherId) {
        return orderService.getProductOrdersByTeacherId(teacherId);
    }
}
