package com.binhai.zhanhui.service;

import com.binhai.zhanhui.dto.ChangePasswordRequest;
import com.binhai.zhanhui.dto.LoginRequest;
import com.binhai.zhanhui.dto.LoginResponse;
import com.binhai.zhanhui.dto.RegisterRequest;
import com.binhai.zhanhui.entity.User;
import com.binhai.zhanhui.entity.UserProfile;
import com.binhai.zhanhui.mapper.UserMapper;
import com.binhai.zhanhui.mapper.UserProfileMapper;
import com.binhai.zhanhui.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户服务
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userMapper.selectByUsername(request.getUsername());
        String token = jwtUtil.generateToken(user.getUsername());

        return new LoginResponse(token, user.getUsername(), user.getRole(), user.getId());
    }

    @Transactional
    public User register(RegisterRequest request) {
        // 检查用户名是否已存在
        User existingUser = userMapper.selectByUsername(request.getUsername());
        if (existingUser != null) {
            throw new RuntimeException("用户名已存在");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword()); // 明文密码
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setRole(request.getRole() != null ? request.getRole() : "CUSTOMER");
        user.setStatus("ACTIVE");

        userMapper.insert(user);

        // 创建默认个人信息
        UserProfile profile = new UserProfile();
        profile.setUserId(user.getId());
        profile.setRealName(request.getUsername());
        userProfileMapper.insert(profile);

        return user;
    }

    public User getCurrentUser(String username) {
        return userMapper.selectByUsername(username);
    }

    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    public List<User> searchUsers(String username, String role, String status) {
        return userMapper.selectByCondition(username, role, status);
    }

    @Transactional
    public User updateUser(Long id, User userDetails) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        user.setEmail(userDetails.getEmail());
        user.setPhone(userDetails.getPhone());
        user.setAvatar(userDetails.getAvatar());
        userMapper.update(user);

        return user;
    }

    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        if (!request.getOldPassword().equals(user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }

        user.setPassword(request.getNewPassword()); // 明文密码
        userMapper.update(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        userMapper.delete(id);
    }

    @Transactional
    public void updateUserStatus(Long id, String status) {
        userMapper.updateStatus(id, status);
    }

    public UserProfile getUserProfile(Long userId) {
        return userProfileMapper.selectByUserId(userId);
    }

    @Transactional
    public void updateUserProfile(UserProfile profile) {
        UserProfile existing = userProfileMapper.selectByUserId(profile.getUserId());
        if (existing == null) {
            userProfileMapper.insert(profile);
        } else {
            userProfileMapper.update(profile);
        }
    }
}
