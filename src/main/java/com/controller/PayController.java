package com.controller;

import com.service.OrderService;
import com.service.PayService;
import com.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api/pay")
public class PayController {

    @Autowired
    private PayService payService;

    @Autowired
    private OrderService orderService;

    // 发起支付宝支付
    @PostMapping("/alipay")
    public Result<?> alipay(@RequestBody Map<String, Object> params) {
        Integer orderId = (Integer) params.get("orderId");
        try {
            // 获取订单信息
            Map<String, Object> orderInfo = orderService.getOrderByIdForPay(orderId);
            if (orderInfo == null) {
                return Result.error("订单不存在");
            }

            // 生成支付表单
            String payForm = payService.createAlipayOrder(
                    (com.entity.Order) orderInfo.get("order")
            );
            return Result.success(payForm);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("生成支付链接失败: " + e.getMessage());
        }
    }

    // 支付宝异步回调
    @PostMapping("/alipay/notify")
    public String alipayNotify(HttpServletRequest request) {
        if (payService.verifyAlipayNotify(request)) {
            String orderNo = request.getParameter("out_trade_no");
            String tradeStatus = request.getParameter("trade_status");

            if ("TRADE_SUCCESS".equals(tradeStatus)) {
                // 更新订单状态
                orderService.updateOrderStatusByOrderNo(orderNo, 1);
            }
            return "success";
        }
        return "failure";
    }

    // 支付宝同步回调
    @GetMapping("/alipay/return")
    public String alipayReturn(HttpServletRequest request) {
        if (payService.verifyAlipayNotify(request)) {
            String orderNo = request.getParameter("out_trade_no");
            // 跳转到订单详情页
            return "redirect:/order/detail?orderNo=" + orderNo;
        }
        return "redirect:/order/list";
    }
}