package com.binhai.zhanhui.service;

import com.binhai.zhanhui.entity.Feedback;
import com.binhai.zhanhui.entity.Notification;
import com.binhai.zhanhui.mapper.FeedbackMapper;
import com.binhai.zhanhui.mapper.NotificationMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 留言反馈服务
 */
@Service
public class FeedbackService {

    @Autowired
    private FeedbackMapper feedbackMapper;

    @Autowired
    private NotificationMapper notificationMapper;

    public Feedback getFeedbackById(Long id) {
        return feedbackMapper.selectById(id);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackMapper.selectAll();
    }

    public List<Feedback> searchFeedbacks(Long userId, String type, String status) {
        return feedbackMapper.selectByCondition(userId, type, status);
    }

    @Transactional
    public Feedback createFeedback(Feedback feedback) {
        feedbackMapper.insert(feedback);
        return feedback;
    }

    @Transactional
    public Feedback replyFeedback(Long id, String reply) {
        Feedback feedback = feedbackMapper.selectById(id);
        if (feedback == null) {
            throw new RuntimeException("反馈不存在");
        }

        feedbackMapper.reply(id, reply);

        // 发送通知给用户
        Notification notification = new Notification();
        notification.setUserId(feedback.getUserId());
        notification.setTitle("反馈已回复");
        notification.setContent("您提交的反馈已有回复：" + reply);
        notification.setType("SYSTEM");
        notificationMapper.insert(notification);

        return feedback;
    }

    @Transactional
    public void deleteFeedback(Long id) {
        feedbackMapper.delete(id);
    }
}
