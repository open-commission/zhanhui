package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Notification;
import com.binhai.zhanhui.mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 通知服务
 */
@Service
public class NotificationService {

    @Autowired
    private NotificationMapper notificationMapper;

    public Notification getNotificationById(Long id) {
        return notificationMapper.selectById(id);
    }

    public List<Notification> getNotificationsByUserId(Long userId) {
        return notificationMapper.selectByUserId(userId);
    }

    public List<Notification> getUnreadNotificationsByUserId(Long userId) {
        return notificationMapper.selectUnreadByUserId(userId);
    }

    public List<Notification> getAllNotifications() {
        return notificationMapper.selectAll();
    }

    @Transactional
    public Notification createNotification(Notification notification) {
        notificationMapper.insert(notification);
        return notification;
    }

    @Transactional
    public void markAsRead(Long id) {
        notificationMapper.markAsRead(id);
    }

    @Transactional
    public void markAllAsRead(Long userId) {
        notificationMapper.markAllAsRead(userId);
    }

    @Transactional
    public void deleteNotification(Long id) {
        notificationMapper.delete(id);
    }
}
