package com.service;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.request.AlipayTradePagePayRequest;
import com.alipay.api.response.AlipayTradePagePayResponse;
import com.alipay.api.internal.util.AlipaySignature;
import com.entity.Order;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import javax.annotation.PostConstruct;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Service
public class PayService {

    private static final Logger logger = LoggerFactory.getLogger(PayService.class);

    @Value("${alipay.app-id}")
    private String appId;

    @Value("${alipay.app-private-key}")
    private String appPrivateKey;

    @Value("${alipay.alipay-public-key}")
    private String alipayPublicKey;

    @Value("${alipay.notify-url}")
    private String notifyUrl;

    @Value("${alipay.return-url}")
    private String returnUrl;

    @Value("${alipay.gateway-url}")
    private String gatewayUrl;

    // 构造函数，打印配置值
    public PayService() {
        logger.info("PayService initialized");
    }

    // 初始化支付宝客户端
    private AlipayClient initClient() {
        logger.info("PayService initClient called");
        logger.info("appId: {}", appId);
        logger.info("appPrivateKey length: {}", (appPrivateKey != null ? appPrivateKey.length() : "null"));
        logger.info("alipayPublicKey length: {}", (alipayPublicKey != null ? alipayPublicKey.length() : "null"));
        logger.info("gatewayUrl: {}", gatewayUrl);
        logger.info("notifyUrl: {}", notifyUrl);
        logger.info("returnUrl: {}", returnUrl);
        return new DefaultAlipayClient(
                gatewayUrl,
                appId,
                appPrivateKey,
                "JSON",
                "UTF-8",
                alipayPublicKey,
                "RSA2"
        );
    }

    // 生成支付宝支付链接
    public String createAlipayOrder(Order order) throws AlipayApiException {
        AlipayClient client = initClient();

        AlipayTradePagePayRequest request = new AlipayTradePagePayRequest();
        request.setNotifyUrl(notifyUrl);
        request.setReturnUrl(returnUrl);

        // 构建请求参数
        Map<String, String> bizContent = new HashMap<>();
        bizContent.put("out_trade_no", order.getOrderNo());
        bizContent.put("total_amount", String.valueOf(order.getTotalAmount()));
        bizContent.put("subject", "艺术教育平台订单");
        bizContent.put("product_code", "FAST_INSTANT_TRADE_PAY");

        // 将bizContent转换为JSON字符串
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonBizContent = objectMapper.writeValueAsString(bizContent);
            request.setBizContent(jsonBizContent);
        } catch (Exception e) {
            throw new AlipayApiException("JSON转换失败", e);
        }
        AlipayTradePagePayResponse response = client.pageExecute(request);
        return response.getBody();
    }

    // 验证支付宝回调签名
    public boolean verifyAlipayNotify(HttpServletRequest request) {
        try {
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

            // 验证签名
            return com.alipay.api.internal.util.AlipaySignature.rsaCheckV1(
                    params,
                    alipayPublicKey,
                    "UTF-8",
                    "RSA2"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // 获取支付宝配置值
    public Map<String, Object> getAlipayConfig() {
        Map<String, Object> config = new HashMap<>();
        config.put("appId", appId);
        config.put("appPrivateKeyLength", appPrivateKey != null ? appPrivateKey.length() : 0);
        config.put("alipayPublicKeyLength", alipayPublicKey != null ? alipayPublicKey.length() : 0);
        config.put("gatewayUrl", gatewayUrl);
        config.put("notifyUrl", notifyUrl);
        config.put("returnUrl", returnUrl);
        return config;
    }
}