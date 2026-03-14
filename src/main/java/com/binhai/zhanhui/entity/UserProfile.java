package com.binhai.zhanhui.entity;

import lombok.Data;

/**
 * 用户个人信息
 */
@Data
public class UserProfile {
    private Long id;
    private Long userId;
    private String realName;
    private String companyName;
    private String companyLogo;
    private String slogan;
    private String description;
    private String interests;
}
