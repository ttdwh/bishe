package com.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * 邮箱验证码工具类（修复地址格式、添加清洗逻辑）
 */
@Slf4j
@Component
public class EmailCodeUtils {

    // 注入邮件发送器
    @Autowired
    private JavaMailSender javaMailSender;

    // 注入Redis模板
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    // 从配置文件读取发件人邮箱
    @Value("${spring.mail.username}")
    private String fromEmail;

    // 验证码有效期：5分钟（单位：秒）
    private static final long CODE_EXPIRE_SECONDS = 300;
    // 验证码长度：6位数字
    private static final int CODE_LENGTH = 6;
    // Redis key前缀
    private static final String REDIS_KEY_PREFIX = "email:code:";

    /**
     * 生成并发送邮箱验证码
     * @param toEmail 收件人邮箱（可能带引号/空格等脏数据）
     * @return 生成的验证码（返回给前端，可选）
     */
    public String sendEmailCode(String toEmail) {
        // ========== 核心修复：清洗邮箱地址 ==========
        String cleanEmail = cleanEmailAddress(toEmail);
        // 校验清洗后的地址是否合法
        if (!isValidEmail(cleanEmail)) {
            log.error("邮箱地址不合法：原始地址={}，清洗后地址={}", toEmail, cleanEmail);
            throw new IllegalArgumentException("邮箱地址格式错误，请检查！");
        }

        // 1. 生成6位数字验证码
        String code = generateRandomCode();
        log.info("生成邮箱验证码：{}，收件人邮箱：{}", code, cleanEmail);

        // 2. 缓存验证码到Redis（5分钟过期）
        stringRedisTemplate.opsForValue()
                .set(REDIS_KEY_PREFIX + cleanEmail, code, CODE_EXPIRE_SECONDS, TimeUnit.SECONDS);

        // 3. 发送邮件
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail); // 发件人（配置的QQ邮箱）
            message.setTo(cleanEmail);  // 清洗后的收件人邮箱
            message.setSubject("【青少年书画在线教育平台】验证码通知"); // 邮件标题
            message.setText("您的验证码是：" + code + "，有效期5分钟，请及时使用！"); // 邮件内容

            javaMailSender.send(message);
            log.info("邮箱验证码发送成功：收件人={}", cleanEmail);
            return code;
        } catch (Exception e) {
            // 删除Redis缓存（发送失败，验证码无效）
            stringRedisTemplate.delete(REDIS_KEY_PREFIX + cleanEmail);
            log.error("发送邮箱验证码异常：收件人={}", cleanEmail, e);
            throw new RuntimeException("验证码发送失败，请稍后重试！", e);
        }
    }

    /**
     * 清洗邮箱地址：去掉多余字符、修正格式
     */
    private String cleanEmailAddress(String email) {
        if (email == null) {
            return "";
        }
        // 1. 去掉前后空格
        // 2. 去掉所有双引号/单引号（解决日志里带引号的问题）
        // 3. 替换中文符号为英文
        return email.trim()
                .replace("\"", "")  // 去掉双引号
                .replace("'", "")   // 去掉单引号
                .replace("＠", "@")  // 中文@ → 英文@
                .replace("。", ".")  // 中文点 → 英文点
                .replace("\n", "")  // 去掉换行符
                .replace("\t", ""); // 去掉制表符
    }

    /**
     * 简单校验邮箱格式（避免明显错误）
     */
    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        // 简单正则：包含@和.，且@不在开头/结尾
        String regex = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";
        return email.matches(regex);
    }

    /**
     * 生成6位随机数字验证码
     */
    private String generateRandomCode() {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }

    /**
     * 验证验证码是否正确
     * @param email 收件人邮箱
     * @param code  用户输入的验证码
     * @return true=正确，false=错误/过期
     */
    public boolean verifyCode(String email, String code) {
        String cleanEmail = cleanEmailAddress(email);
        String cacheCode = stringRedisTemplate.opsForValue().get(REDIS_KEY_PREFIX + cleanEmail);
        if (cacheCode == null) {
            log.warn("验证码已过期或不存在：收件人={}", cleanEmail);
            return false;
        }
        boolean match = cacheCode.equals(code);
        if (match) {
            // 验证成功，删除缓存（验证码一次性使用）
            stringRedisTemplate.delete(REDIS_KEY_PREFIX + cleanEmail);
            log.info("验证码验证成功：收件人={}", cleanEmail);
        } else {
            log.warn("验证码错误：收件人={}，用户输入={}，缓存值={}", cleanEmail, code, cacheCode);
        }
        return match;
    }
}