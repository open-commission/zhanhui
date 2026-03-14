package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Feedback;
import com.binhai.zhanhui.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 留言反馈控制器
 * 功能 20：留言建议反馈
 */
@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @GetMapping
    public Result<List<Feedback>> getAllFeedbacks(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status) {
        List<Feedback> feedbacks = feedbackService.searchFeedbacks(userId, type, status);
        return Result.success(feedbacks);
    }

    @GetMapping("/{id}")
    public Result<Feedback> getFeedbackById(@PathVariable Long id) {
        Feedback feedback = feedbackService.getFeedbackById(id);
        return feedback != null ? Result.success(feedback) : Result.error("反馈不存在");
    }

    @PostMapping
    @RequireRole({"CUSTOMER"})
    public Result<Feedback> createFeedback(@RequestBody Feedback feedback) {
        try {
            Feedback created = feedbackService.createFeedback(feedback);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/reply")
    @RequireRole({"ADMIN"})
    public Result<Feedback> replyFeedback(@PathVariable Long id, @RequestParam String reply) {
        try {
            Feedback replied = feedbackService.replyFeedback(id, reply);
            return Result.success(replied);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Void> deleteFeedback(@PathVariable Long id) {
        try {
            feedbackService.deleteFeedback(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
