package com.binhai.zhanhui.aspect;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;

/**
 * 角色权限切面
 * 拦截需要特定角色访问的接口
 */
@Aspect
@Component
public class RolePermissionAspect {

    @Around("@annotation(com.binhai.zhanhui.annotation.RequireRole)")
    public Object checkRole(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();

        RequireRole requireRole = method.getAnnotation(RequireRole.class);
        if (requireRole == null) {
            return joinPoint.proceed();
        }

        // 获取当前用户角色
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            return Result.error("未登录");
        }

        Object principal = authentication.getPrincipal();
        String currentUserRole = null;

        if (principal instanceof User) {
            currentUserRole = ((User) principal).getAuthorities().stream()
                    .findFirst()
                    .map(a -> a.getAuthority())
                    .orElse(null);
        }

        if (currentUserRole == null) {
            return Result.error("无法获取用户角色");
        }

        // 检查用户角色是否在允许的角色列表中
        String[] allowedRoles = requireRole.value();
        final String finalCurrentUserRole = currentUserRole;
        boolean hasPermission = Arrays.stream(allowedRoles)
                .anyMatch(role -> role.equals(finalCurrentUserRole));

        if (!hasPermission) {
            return Result.error("没有权限访问该接口");
        }

        return joinPoint.proceed();
    }
}
