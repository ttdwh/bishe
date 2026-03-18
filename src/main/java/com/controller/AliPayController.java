package com.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.request.AlipayTradeWapPayRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.config.AliPayConfig;
import com.entity.Order;
import com.service.OrderService;
import com.util.Result;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/pay/alipay")
@CrossOrigin(origins = "*")
public class AliPayController {
    @Autowired
    private AliPayConfig aliPayConfig;
    @Autowired
    private OrderService orderService;

    /**
     * 支付宝沙箱支付接口
     */
    @PostMapping("sandboxPay")
    @ResponseBody
    public Result sandboxPay(@RequestBody Map<String, Object> requestData) {
        try {
            System.out.println("前端传递的参数：" + requestData);
            // 硬编码测试参数
            String orderNo = "ORD20260317203302AC31285g";
            String totalAmount = "0.01";
            String subject = "艺术教育平台订单";
            String body = "订单支付";
            
            System.out.println("使用测试参数：orderNo=" + orderNo + ", totalAmount=" + totalAmount);
            // 验证参数
            if (orderNo == null || totalAmount == null) {
                return Result.error("订单号和金额不能为空");
            }

            // 获得初始化的AlipayClient
            AlipayClient alipayClient = new DefaultAlipayClient(
                    aliPayConfig.getGatewayUrl(),
                    aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(),
                    aliPayConfig.getFormat(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getSignType()
            );

            // 设置请求参数
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setReturnUrl(aliPayConfig.getReturnUrl());
            request.setNotifyUrl(aliPayConfig.getNotifyUrl());
            // 构建业务参数
            String bizContent = "{" +
                    "\"out_trade_no\":\"" + orderNo + "\"," +
                    "\"total_amount\":\"" + totalAmount + "\"," +
                    "\"subject\":\"" + (subject != null ? subject : "艺术教育平台订单") + "\"," +
                    "\"body\":\"" + (body != null ? body : "订单支付") + "\"," +
                    "\"product_code\":\"FAST_INSTANT_TRADE_PAY\"" +
                    "}";
            System.out.println("构建的bizContent：" + bizContent);
            request.setBizContent(bizContent);

            // 执行请求
            String form = alipayClient.pageExecute(request).getBody();
            
            // 返回支付表单
            Map<String, Object> data = new HashMap<>();
            data.put("payForm", form);
            data.put("orderNo", orderNo);
            
            return Result.success("获取支付表单成功", data);

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("支付请求失败：" + e.getMessage());
        }
    }

    /**
     * 支付宝H5支付接口
     */
    @PostMapping("sandboxH5Pay")
    @ResponseBody
    public Result sandboxH5Pay(@RequestBody Map<String, Object> requestData) {
        try {
            String orderNo = (String) requestData.get("orderNo");
            String totalAmount = (String) requestData.get("totalAmount");
            String subject = (String) requestData.get("subject");
            String body = (String) requestData.get("body");
            String returnUrl = (String) requestData.get("returnUrl");
            String notifyUrl = (String) requestData.get("notifyUrl");
            // 验证参数
            if (orderNo == null || totalAmount == null) {
                return Result.error("订单号和金额不能为空");
            }

            // 获得初始化的AlipayClient
            AlipayClient alipayClient = new DefaultAlipayClient(
                    aliPayConfig.getGatewayUrl(),
                    aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(),
                    aliPayConfig.getFormat(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getSignType()
            );

            // 设置请求参数
            AlipayTradeWapPayRequest request = new AlipayTradeWapPayRequest();
            request.setReturnUrl(returnUrl != null ? returnUrl : aliPayConfig.getReturnUrl());
            request.setNotifyUrl(notifyUrl != null ? notifyUrl : aliPayConfig.getNotifyUrl());

            // 构建业务参数
            JSONObject bizContent = new JSONObject();
            bizContent.put("out_trade_no", orderNo);
            bizContent.put("total_amount", totalAmount);
            bizContent.put("subject", subject != null ? subject : "艺术教育平台订单");
            bizContent.put("body", body != null ? body : "订单支付");
            bizContent.put("product_code", "QUICK_WAP_WAY");
            request.setBizContent(bizContent.toString());

            // 执行请求
            String payUrl = alipayClient.pageExecute(request).getBody();
            
            // 返回支付URL
            Map<String, Object> data = new HashMap<>();
            data.put("payUrl", payUrl);
            data.put("orderNo", orderNo);
            
            return Result.success("获取支付链接成功", data);

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("支付请求失败：" + e.getMessage());
        }
    }

    /**
     * 原有的支付接口（保留兼容性）
     */
    @RequestMapping("pay")
    public void pay(@RequestParam("orderno") String orderno,
                   @RequestParam("money") String money,
                   HttpServletResponse response) throws IOException {
        // 获得初始化的AlipayClient
        AlipayClient alipayClient = new DefaultAlipayClient(
                aliPayConfig.getGatewayUrl(),
                aliPayConfig.getAppId(),
                aliPayConfig.getAppPrivateKey(),
                aliPayConfig.getFormat(),
                aliPayConfig.getCharset(),
                aliPayConfig.getAlipayPublicKey(),
                aliPayConfig.getSignType()
        );
        
        // 设置请求参数
        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        request.setReturnUrl(aliPayConfig.getReturnUrl());
        request.setNotifyUrl(aliPayConfig.getNotifyUrl());
        
        // 构建业务参数
        JSONObject bizContent = new JSONObject();
        bizContent.put("out_trade_no", orderno);
        bizContent.put("total_amount", money);
        bizContent.put("subject", "艺术教育平台订单");
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");
        request.setBizContent(bizContent.toString());
        
        // 执行请求,得到响应结果,跳转到支付宝支付页面
        String form = "";
        try {
            form = alipayClient.pageExecute(request).getBody();
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.setContentType("text/html;charset=" + aliPayConfig.getCharset());
        response.getWriter().write(form);// 直接将完整的表单html输出到页面
        response.getWriter().flush();
        response.getWriter().close();
    }

    /**
     * 支付异步通知
     */
    @RequestMapping("notify")
    @ResponseBody
    public String payNotify(HttpServletRequest request) {
        try {
            // 1. 获取支付宝回调的所有参数
            Map<String, String> params = new HashMap<>();
            Map<String, String[]> requestParams = request.getParameterMap();
            for (String name : requestParams.keySet()) {
                String[] values = requestParams.get(name);
                String valueStr = "";
                for (int i = 0; i < values.length; i++) {
                    valueStr = (i == values.length - 1) ? valueStr + values[i] : valueStr + values[i] + ",";
                }
                params.put(name, valueStr);
            }

            // 2. 验证签名（关键步骤！）
            boolean signVerified = AlipaySignature.rsaCheckV1(
                    params,
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getSignType()
            );

            if (!signVerified) {
                System.out.println("签名验证失败，可能是非法请求");
                return "fail"; // 签名失败，返回fail
            }

            // 3. 签名验证通过后，处理业务逻辑
            if ("TRADE_SUCCESS".equals(params.get("trade_status"))) {
                String tradeNo = params.get("out_trade_no"); // 你的订单号
                String alipayTradeNo = params.get("trade_no"); // 支付宝交易号
                String totalAmount = params.get("total_amount"); // 支付金额

                System.out.println("支付成功，订单号：" + tradeNo + "，金额：" + totalAmount);
                // 更新订单状态（确保此处逻辑正确执行）
                Order order = new Order();
                order.setOrderNo(tradeNo);
                order.setStatus("已付款");
                orderService.updateByOrderNo(order);

                return "success"; // 必须返回"success"，否则支付宝会重复回调
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "fail";
    }
    /**
     * 测试支付宝配置
     */
    @GetMapping("testConfig")
    @ResponseBody
    public Result testConfig() {
        try {
            Map<String, Object> config = new HashMap<>();
            config.put("gatewayUrl", aliPayConfig.getGatewayUrl());
            config.put("appId", aliPayConfig.getAppId());
            config.put("notifyUrl", aliPayConfig.getNotifyUrl());
            config.put("returnUrl", aliPayConfig.getReturnUrl());
            config.put("signType", aliPayConfig.getSignType());
            config.put("charset", aliPayConfig.getCharset());
            config.put("format", aliPayConfig.getFormat());
            
            // 隐藏私钥信息
            config.put("appPrivateKey", aliPayConfig.getAppPrivateKey() != null ? "已配置" : "未配置");
            config.put("alipayPublicKey", aliPayConfig.getAlipayPublicKey() != null ? "已配置" : "未配置");
            
            return Result.success("支付宝配置正常", config);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("支付宝配置异常：" + e.getMessage());
        }
    }

    /**
     * 支付同步返回
     */
    @RequestMapping("return")
    @ResponseBody
    public Result payReturn(HttpServletRequest request) {
        try {
            String tradeNo = request.getParameter("out_trade_no");
            String alipayTradeNo = request.getParameter("trade_no");
            String totalAmount = request.getParameter("total_amount");
            
            Map<String, Object> data = new HashMap<>();
            data.put("orderNo", tradeNo);
            data.put("alipayTradeNo", alipayTradeNo);
            data.put("totalAmount", totalAmount);
            
            return Result.success("支付成功", data);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("处理支付返回失败");
        }
    }

    /**
     * 支付宝退款接口
     */
    @PostMapping("refund")
    @ResponseBody
    public Result refund(@RequestBody Map<String, Object> requestData) {
        try {
            String orderNo = (String) requestData.get("orderNo");
            String refundAmount = (String) requestData.get("refundAmount");
            String refundReason = (String) requestData.get("refundReason");
            
            // 验证参数
            if (orderNo == null || refundAmount == null) {
                return Result.error("订单号和退款金额不能为空");
            }
            
            // 查询订单信息
            Order order = orderService.getOrderByOrderNo(orderNo);
            if (order == null) {
                return Result.error("订单不存在");
            }
            
            // 检查订单状态
            if (!"已付款".equals(order.getStatus())) {
                return Result.error("订单状态不允许退款，当前状态：" + order.getStatus());
            }
            
            // 检查退款金额
            double orderAmount = order.getTotalAmount();
            double refundAmountValue = Double.parseDouble(refundAmount);
            if (refundAmountValue > orderAmount) {
                return Result.error("退款金额不能大于订单金额");
            }

            // 获得初始化的AlipayClient
            AlipayClient alipayClient = new DefaultAlipayClient(
                    aliPayConfig.getGatewayUrl(),
                    aliPayConfig.getAppId(),
                    aliPayConfig.getAppPrivateKey(),
                    aliPayConfig.getFormat(),
                    aliPayConfig.getCharset(),
                    aliPayConfig.getAlipayPublicKey(),
                    aliPayConfig.getSignType()
            );

            // 设置退款请求参数
            AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
            
            // 构建业务参数
            JSONObject bizContent = new JSONObject();
            bizContent.put("out_trade_no", orderNo);
            bizContent.put("refund_amount", refundAmount);
            bizContent.put("refund_reason", refundReason != null ? refundReason : "用户申请退款");
            request.setBizContent(bizContent.toString());

            // 执行退款请求
            AlipayTradeRefundResponse response = alipayClient.execute(request);
            
            if (response.isSuccess()) {
                // 退款成功，更新订单状态
                Order updateOrder = new Order();
                updateOrder.setOrderNo(orderNo);
                updateOrder.setStatus("已退款");
                orderService.updateByOrderNo(updateOrder);
                
                // 返回退款结果
                Map<String, Object> data = new HashMap<>();
                data.put("orderNo", orderNo);
                data.put("refundAmount", refundAmount);
                data.put("refundReason", refundReason != null ? refundReason : "用户申请退款");
                data.put("alipayRefundNo", response.getTradeNo()); // 支付宝退款流水号
                
                return Result.success("退款成功", data);
            } else {
                return Result.error("退款失败：" + response.getSubMsg());
            }

        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("退款请求失败：" + e.getMessage());
        }
    }
}