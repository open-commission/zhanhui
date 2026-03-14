package com.binhai.zhanhui.dto;

import lombok.Data;

/**
 * 注册请求 DTO
 */
@Data
public class RegisterRequest {
    private String username;
    private String password;
    private String email;
    private String phone;
    private String role;
}
