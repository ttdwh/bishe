package com.util;

import com.alibaba.fastjson.JSONObject;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.internal.util.AlipaySignature;
import com.alipay.api.request.AlipayTradePagePayRequest;

import java.util.HashMap;
import java.util.Map;

public class AlipayTest {
    public static void main(String[] args) {
        try {
            // 支付宝配置
            String gatewayUrl = "https://openapi-sandbox.dl.alipaydev.com/gateway.do";
            String appId = "9021000149646267";
            String appPrivateKey = "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDD1UTQpveAHtJ2z6v2PjvY6JlCh7rt3ou9SH6iWWKzSErmWLIpNz8CEZG8HKcgy95Awqp8+hzZVpCbypIQk1bHlSS8Gn6vICPFA/UuPEA/+YcNzy6ZHexJvMTcTuCRM68e1bfYYBc4/gIFggr86oJcKrWCMU5U+4xV+rkE4mRo48fD5gFxzHZTn4JOxvtgicIYci/gTxYE9ckAiBTiSGwbEbnNljcIHgFt99Yv57CZvJ6jm6cUt1sVmnpWMmp7tOvey+IwO1wVj25RYC5pzgcYF2184gUbZ788/RTLXL+wcd0EYAdf2V6qBYh2Fx8yT1FUVJWFmpaoy4zCHd1AzKMHAgMBAAECggEAYSo/I5vEb6BbYrH1q48DWMNHz7fSqtVh1j/S/TCGhVfYOeRGOab8r0USXxiEYARnORCdULc0ey21QGdJA8pnI02/1Uj8FF5JASbOjus8IcHoHZTvlO9A3vE3Z+wHBmRzfkQiHMzImPGHBT6ZvxWIKrzSJE/cgtPwtHRbOq4tjdCgehRYztSyjIz6eBKHNq82K4JeH4580dIOQ6tiw+mUSY1+3EBgw7iTy5rODiNcz9VHBDgyYXlC+bUeS01qEv2Vj2zRj3k5lAlych3UNw02/GhptiyUM36r39em/UMmiXAVYKwATsnBwRm6WNnVbTW5MZqJKLq3QlNE/gHNqzuUeQKBgQDllk9ZGlLt/IOpWLl9NomrYAQ/y0OkQtrL4z3vTzg1qtW9t1m8UTD5AiPYxRs2jEpNt2ugYMPnuh0HhOaz5tMk6O40CBlL4Clt40GRMxGjS4Hsdu62eNHJOn2ENtK2cMLOes9zmPfkZufiDlIRjClMCN5bjo0RJ/2k+qphHc7mTQKBgQDaXNmwAic2J3NWfBhY4HUGUNGwbF1z0Yd7sg6R4NgL5o5w8+iwX/PMqEVQUXn8ZKUg3PO5QLw8L1y6p1H8IHIi8DXVC87zH9euYhqAfKSdGbPuc1tDvRImzSXlFGh/4yZc26LBduR/GOHeSC7AXIFPgFJsOxcwfAFwMmefhlAAowKBgQCk9tXY3jNMUS6BVgEh2TgebYVgGTtnIap46bUs6K0o0rF1+fJ+f5BCu6jqLuaY0UDqiqrIt/7L2EzXhEUIawi38q6FsHQMsurRzILmQ92eibi3IdXwQuvqPR7HC2VoNamkF1ZMZ1NnSBHBuix5804RFiY/fzQZabS1AG/ADF0H2QKBgQCdknsT47nf/j/gnNQE7pQD5rYqFUiqlvypaifRZOsCS3FmWNwEynjnqlW6S9E3LHlsaYUGnYw38gV8O9mRkuhKBgUSo97G2qeNEwYEye0P4MhSvbOSAhHjJg6+bCesgYHhaCzeZqkkfhQfjv8NmLNHZ1YS++ET/6gaCoV0PDvm+QKBgAXwQ6+3UWDLmd6pfpdwUiKIvg4uuzDiZ4j11AMkdosc77yBGZj7e9DTdiRpIoiL6bG8KxaFpbQv1bhzziEwBdSvFmxLs6u+fB31lCMW/hB9RT7VIlCXHGDclofAfowBEZm/stwkmzBaSs4I/a7yhdeWsG+wE5bSzSKzq1QXgBSW";
            String alipayPublicKey = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAg2WuJZeOsr09Z2OIdxk/UgLQH8xb+cEEv/c6xqo5R8KTnaxsrNxivUgVSD5Q3wT1q320pYKCmGLirWT8VH3YBBZB7uCi54ZkoAfUfa010RBCuQzigJ0L1Y2yodQ/cwx8kzfYgLNy8adFhNb8eejYNbIQeaynDRNDoGwN5DVfwSZwNTfXX1hhQQA1T0YNs7DtraSDpbHYDqm5bQyKWeAxvVZMp+WFQUHNPZgp2AxLw/4W7QLM7Oh3w0BqcBw54RR6t9RSWNOOGeDOEJJ4dEkGTUF+j4hUvfZLKyPlheFaLaVTVCLc/cjnGdZP1rHleWNycNtx1H2HVyU8+qF7Tqz+WQIDAQAB";
            String charset = "UTF-8";
            String signType = "RSA2";
            String format = "JSON";
            String returnUrl = "https://d96e11a.r16.cpolar.top/api/pay/alipay/return";
            String notifyUrl = "https://d96e11a.r16.cpolar.top/api/pay/alipay/notify";

            // 测试参数
            String orderNo = "ORD20260317203302AC31285g";
            String totalAmount = "0.01";
            String subject = "艺术教育平台订单";
            String body = "订单支付";

            // 获得初始化的AlipayClient
            AlipayClient alipayClient = new DefaultAlipayClient(
                    gatewayUrl,
                    appId,
                    appPrivateKey,
                    format,
                    charset,
                    alipayPublicKey,
                    signType
            );

            // 设置请求参数
            AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
            request.setReturnUrl(returnUrl);
            request.setNotifyUrl(notifyUrl);

            // 构建业务参数
            JSONObject bizContent = new JSONObject();
            bizContent.put("out_trade_no", orderNo);
            bizContent.put("total_amount", totalAmount);
            bizContent.put("subject", subject);
            bizContent.put("body", body);
            bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");

            System.out.println("构建的bizContent：" + bizContent.toString());

            request.setBizContent(bizContent.toString());

            // 执行请求
            String form = alipayClient.pageExecute(request).getBody();

            System.out.println("生成的支付表单：" + form);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}