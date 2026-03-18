package com.controller;

import com.service.PayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @Autowired
    private PayService payService;

    @GetMapping("/alipay/config")
    public Map<String, Object> getAlipayConfig() {
        return payService.getAlipayConfig();
    }
}
