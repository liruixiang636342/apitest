package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class DemoApplication {

//    @Configuration
//    public class CorsConfig implements WebMvcConfigurer {
//
//        @Override
//        public void addCorsMappings(CorsRegistry registry) {
//            registry.addMapping("/api/**") // 允许所有/api开头的路径
//                    .allowedOrigins("http://localhost", "http://127.0.0.1") // 允许的前端地址
//                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // 允许的HTTP方法
//                    .allowedHeaders("*") // 允许所有请求头
//                    .allowCredentials(true) // 允许携带cookie
//                    .maxAge(3600); // 预检请求的缓存时间
//        }
//    }
	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
