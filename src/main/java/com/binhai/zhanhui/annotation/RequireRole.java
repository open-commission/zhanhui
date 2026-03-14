package com.binhai.zhanhui.annotation;

import java.lang.annotation.*;

/**
 * 角色权限注解
 * 用于标识需要特定角色才能访问的接口
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequireRole {
    /**
     * 允许访问的角色列表
     */
    String[] value();
}
