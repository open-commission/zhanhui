package com.binhai.zhanhui;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 展会管理系统主启动类
 */
@SpringBootApplication
@MapperScan("com.binhai.zhanhui.mapper")
public class ZhanhuiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZhanhuiApplication.class, args);
    }
}
