package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController // 确保有这个注解
public class TimeApiController {

    // 确保路径完全匹配 "/api/time"
    @GetMapping("/api/time")
    public String getCurrentTime() {
        System.out.println("✅ API被调用成功: " + LocalDateTime.now());
        return "服务器时间: " + LocalDateTime.now().toString();

    }
}