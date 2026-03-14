package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.config.MenuConfig;
import com.binhai.zhanhui.dto.ChangePasswordRequest;
import com.binhai.zhanhui.dto.LoginRequest;
import com.binhai.zhanhui.dto.LoginResponse;
import com.binhai.zhanhui.dto.RegisterRequest;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.User;
import com.binhai.zhanhui.entity.UserProfile;
import com.binhai.zhanhui.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        try {
            LoginResponse response = userService.login(request);
            // 获取用户菜单
            List<Map<String, Object>> menus = MenuConfig.getMenusByRole(response.getRole());
            
            Map<String, Object> user = new HashMap<>();
            user.put("id", response.getUserId());
            user.put("username", response.getUsername());
            user.put("role", response.getRole());
            
            Map<String, Object> result = new HashMap<>();
            result.put("token", response.getToken());
            result.put("user", user);
            result.put("menus", menus);
            
            return Result.success(result);
        } catch (Exception e) {
            return Result.error("用户名或密码错误");
        }
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/me")
    public Result<Map<String, Object>> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        if (userDetails == null) {
            return Result.error("未登录");
        }
        User user = userService.getCurrentUser(userDetails.getUsername());
        user.setPassword(null);
        
        // 获取用户菜单
        List<Map<String, Object>> menus = MenuConfig.getMenusByRole(user.getRole());
        
        Map<String, Object> result = new HashMap<>();
        result.put("user", user);
        result.put("menus", menus);
        
        return Result.success(result);
    }

    @PostMapping("/change-password")
    public Result<Void> changePassword(@AuthenticationPrincipal UserDetails userDetails,
                                        @RequestBody ChangePasswordRequest request) {
        if (userDetails == null) {
            return Result.error("未登录");
        }
        User user = userService.getCurrentUser(userDetails.getUsername());
        try {
            userService.changePassword(user.getId(), request);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/users")
    public Result<List<User>> getAllUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String status) {
        List<User> users = userService.searchUsers(username, role, status);
        users.forEach(u -> u.setPassword(null));
        return Result.success(users);
    }

    @GetMapping("/users/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user != null) {
            user.setPassword(null);
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    @PutMapping("/users/{id}")
    public Result<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        try {
            User updated = userService.updateUser(id, user);
            updated.setPassword(null);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/users/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/users/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            userService.updateUserStatus(id, status);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/profile/{userId}")
    public Result<UserProfile> getUserProfile(@PathVariable Long userId) {
        UserProfile profile = userService.getUserProfile(userId);
        return profile != null ? Result.success(profile) : Result.error("个人信息不存在");
    }

    @PutMapping("/profile")
    public Result<Void> updateUserProfile(@RequestBody UserProfile profile) {
        try {
            userService.updateUserProfile(profile);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
