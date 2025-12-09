package com.example.student.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 跨域配置类
 * 作用：允许前端(Vue)跨域访问后端接口
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 允许所有的访问路径
        registry.addMapping("/**")
                // 允许所有的请求来源 (Spring Boot 2.4+ 推荐使用 allowedOriginPatterns)
                .allowedOriginPatterns("*")
                // 允许的请求方式 (GET, POST, PUT, DELETE 等)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 允许携带凭证 (如 Cookie)
                .allowCredentials(true)
                // 跨域允许时间 (1小时)
                .maxAge(3600);
    }
}