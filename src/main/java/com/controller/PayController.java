package com.controller;

import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.config.AliPayConfig;
import com.entity.Order;
import com.service.OrderService;
import com.util.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestController
@RequestMapping("alipay")
@CrossOrigin(origins = "*")
public class PayController {

    @Autowired
    private AliPayConfig aliPayConfig;
    @Autowired
    private OrderService orderService;

    // ======================== 【鸿蒙专用】H5支付（无报错版） ========================
    // 改成 GET，接收 query 参数
    @GetMapping("h5Pay")
    public void h5Pay(
            @RequestParam("orderNo") String orderNo,
            @RequestParam("totalAmount") String totalAmount,
            @RequestParam(value = "subject", required = false) String subject,
            @RequestParam(value = "body", required = false) String body,
            HttpServletResponse response) {
        try {
            if (orderNo == null || totalAmount == null) {
                response.setContentType("text/html;charset=" + aliPayConfig.getCharset());
                response.getWriter().write("参数错误");
                return;
            }

            AlipayClient alipayClient = new DefaultAlipayClient(
                    aliPayConfig.getGatewayUrl(),
                    aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(),
                    aliPayConfig.getFormat(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getSignType()
            );

            // 用 PC 支付（系统默认密钥支持）
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setReturnUrl(aliPayConfig.getReturnUrl());
            request.setNotifyUrl(aliPayConfig.getNotifyUrl());

            String bizContent = String.format(
                    "{\"out_trade_no\":\"%s\"," +
                            "\"total_amount\":\"%s\"," +
                            "\"subject\":\"%s\"," +
                            "\"body\":\"%s\"," +
                            "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"}",
                    orderNo, totalAmount,
                    subject != null ? subject : "商品",
                    body != null ? body : "商品购买"
            );
            request.setBizContent(bizContent);

            // 直接输出完整支付宝表单到响应
            String form = alipayClient.pageExecute(request).getBody();
            response.setContentType("text/html;charset=" + aliPayConfig.getCharset());
            response.getWriter().write(form);
            response.getWriter().flush();
            response.getWriter().close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ======================== 支付宝异步通知（支付成功回调） ========================
    @PostMapping("notify")
    public String payNotify(HttpServletRequest request) {
        try {
            // 获取所有回调参数（关键修复：只取数组第一个值）
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                if (values != null && values.length > 0) {
                    params.put(name, values[0]); // 只取第一个值！
                }
            }

            // 验签
            boolean signVerified = AlipaySignature.rsaCheckV1(
                    params,
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getSignType()
            );

            if (!signVerified) {
                System.out.println("【回调】验签失败");
                return "fail";
            }

            // 只处理 TRADE_SUCCESS 状态
            if ("TRADE_SUCCESS".equals(params.get("trade_status"))) {
                String orderNo = params.get("out_trade_no");
                System.out.println("【回调】支付成功，订单号：" + orderNo);

                // 获取订单信息
                System.out.println("【回调】开始获取订单信息，订单号：" + orderNo);
                Order order = orderService.getOrderByOrderNo(orderNo);
                if (order != null) {
                    System.out.println("【回调】获取到订单信息，订单ID：" + order.getId() + "，订单状态：" + order.getPayStatus());
                    // 调用payOrder方法处理支付成功逻辑，包括增加课程销量
                    System.out.println("【回调】开始调用payOrder方法，订单ID：" + order.getId());
                    orderService.payOrder(order.getId());
                    System.out.println("【回调】支付成功处理完成，订单ID：" + order.getId());
                } else {
                    System.out.println("【回调】未找到订单，订单号：" + orderNo);
                }

                return "success"; // 必须返回 success，否则支付宝会重试
            } else {
                System.out.println("【回调】非支付成功状态：" + params.get("trade_status"));
                return "fail";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "fail";
        }
    }

    // ======================== 退款接口 ========================
    @PostMapping("refund")
    public Result refund(@RequestBody Map<String, Object> requestData) {
        try {
            String orderNo = (String) requestData.get("orderNo");
            String refundAmount = (String) requestData.get("refundAmount");
            String refundReason = (String) requestData.get("refundReason");

            if (orderNo == null || refundAmount == null) {
                return Result.paramError("订单号和退款金额不能为空");
            }

            Order order = orderService.getOrderByOrderNo(orderNo);
            if (order == null) {
                return Result.notFound("订单不存在");
            }

            AlipayClient alipayClient = new DefaultAlipayClient(
                    aliPayConfig.getGatewayUrl(),
                    aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(),
                    aliPayConfig.getFormat(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getSignType()
            );

            AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
            request.setBizContent(String.format(
                    "{\"out_trade_no\":\"%s\",\"refund_amount\":\"%s\",\"refund_reason\":\"%s\"}",
                    orderNo, refundAmount, refundReason != null ? refundReason : "用户申请退款"
            ));

            AlipayTradeRefundResponse response = alipayClient.execute(request);
            if (response.isSuccess()) {
                Order updateOrder = new Order();
                updateOrder.setOrderNo(orderNo);
                updateOrder.setStatus("已退款");
                updateOrder.setPayStatus(2);
                orderService.updateByOrderNo(updateOrder);
                return Result.success("退款成功");
            } else {
                return Result.error("退款失败：" + response.getSubMsg());
            }

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("退款请求异常");
        }
    }
}