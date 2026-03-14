package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.dto.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 公共接口控制器
 */
@RestController
@RequestMapping("/api/public")
public class PublicController {

    @GetMapping("/test")
    public Result<Map<String, Object>> test() {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "API 运行正常");
        data.put("timestamp", System.currentTimeMillis());
        return Result.success(data);
    }
}
