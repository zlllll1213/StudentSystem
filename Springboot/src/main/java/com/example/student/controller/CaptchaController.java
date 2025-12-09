package com.example.student.controller;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import com.example.student.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/captcha")
public class CaptchaController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    @GetMapping
    public Result<Map<String, String>> getCaptcha() {
        // 1. 生成验证码 (宽, 高, 字符数, 干扰线数)
        LineCaptcha captcha = CaptchaUtil.createLineCaptcha(120, 40, 4, 20);

        // 2. 获取验证码的文字 (比如 "ABCD")
        String code = captcha.getCode();

        // 3. 生成一个唯一标识符 UUID (作为 Redis 的 Key)
        String uuid = UUID.randomUUID().toString();

        // 4. 存入 Redis，设置 2 分钟过期
        // Key: captcha:uuid, Value: code
        redisTemplate.opsForValue().set("captcha:" + uuid, code, 120, TimeUnit.SECONDS);

        // 5. 返回给前端
        Map<String, String> map = new HashMap<>();
        map.put("uuid", uuid);
        map.put("image", captcha.getImageBase64Data()); // 图片的 Base64 编码

        return Result.success(map);
    }
}