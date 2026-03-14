package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Application;
import com.binhai.zhanhui.entity.Notification;
import com.binhai.zhanhui.entity.Booth;
import com.binhai.zhanhui.mapper.ApplicationMapper;
import com.binhai.zhanhui.mapper.BoothMapper;
import com.binhai.zhanhui.mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 参展申请服务
 */
@Service
public class ApplicationService {

    @Autowired
    private ApplicationMapper applicationMapper;

    @Autowired
    private BoothMapper boothMapper;

    @Autowired
    private NotificationMapper notificationMapper;

    public Application getApplicationById(Long id) {
        return applicationMapper.selectById(id);
    }

    public List<Application> getAllApplications() {
        return applicationMapper.selectAll();
    }

    public List<Application> searchApplications(Long exhibitionId, Long exhibitorId, String status) {
        return applicationMapper.selectByCondition(exhibitionId, exhibitorId, status);
    }

    @Transactional
    public Application createApplication(Application application) {
        applicationMapper.insert(application);
        
        // 发送通知给管理员
        Notification notification = new Notification();
        notification.setUserId(1L); // 管理员 ID
        notification.setTitle("新的参展申请");
        notification.setContent("用户提交了新的参展申请，请及时审批");
        notification.setType("APPLICATION");
        notificationMapper.insert(notification);
        
        return application;
    }

    @Transactional
    public Application updateApplication(Long id, Application application) {
        Application existing = applicationMapper.selectById(id);
        if (existing == null) {
            throw new RuntimeException("申请不存在");
        }
        application.setId(id);
        applicationMapper.update(application);
        return application;
    }

    @Transactional
    public Application approveApplication(Long id, Long reviewedBy, String feedback, Long boothId) {
        Application application = applicationMapper.selectById(id);
        if (application == null) {
            throw new RuntimeException("申请不存在");
        }

        // 更新申请状态
        applicationMapper.updateStatus(id, "APPROVED", feedback, reviewedBy);

        // 如果有指定展位，更新展位状态
        if (boothId != null) {
            boothMapper.updateStatus(boothId, "RENTED");
        }

        // 发送通知给参展商
        Notification notification = new Notification();
        notification.setUserId(application.getExhibitorId());
        notification.setTitle("参展申请已通过");
        notification.setContent("您的参展申请已通过审核，" + (feedback != null ? "备注：" + feedback : ""));
        notification.setType("APPLICATION");
        notificationMapper.insert(notification);

        return application;
    }

    @Transactional
    public Application rejectApplication(Long id, Long reviewedBy, String feedback) {
        Application application = applicationMapper.selectById(id);
        if (application == null) {
            throw new RuntimeException("申请不存在");
        }

        applicationMapper.updateStatus(id, "REJECTED", feedback, reviewedBy);

        // 发送通知给参展商
        Notification notification = new Notification();
        notification.setUserId(application.getExhibitorId());
        notification.setTitle("参展申请被驳回");
        notification.setContent("您的参展申请未通过审核，" + (feedback != null ? "原因：" + feedback : ""));
        notification.setType("APPLICATION");
        notificationMapper.insert(notification);

        return application;
    }

    @Transactional
    public Application cancelApplication(Long id, Long exhibitorId) {
        Application application = applicationMapper.selectById(id);
        if (application == null) {
            throw new RuntimeException("申请不存在");
        }
        if (!application.getExhibitorId().equals(exhibitorId)) {
            throw new RuntimeException("无权操作此申请");
        }

        applicationMapper.updateStatus(id, "CANCELLED", "参展商申请取消", exhibitorId);

        // 如果有展位，释放展位
        if (application.getBoothId() != null) {
            boothMapper.updateStatus(application.getBoothId(), "AVAILABLE");
        }

        return application;
    }

    @Transactional
    public void deleteApplication(Long id) {
        applicationMapper.delete(id);
    }
}
