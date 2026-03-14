package com.binhai.zhanhui.controller;

import com.binhai.zhanhui.annotation.RequireRole;
import com.binhai.zhanhui.dto.Result;
import com.binhai.zhanhui.entity.Application;
import com.binhai.zhanhui.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 参展申请控制器
 * 功能 9-12：入驻审批、参展入驻申请、申请进度追踪、申请单审批、展位取消申请
 */
@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping
    public Result<List<Application>> getAllApplications(
            @RequestParam(required = false) Long exhibitionId,
            @RequestParam(required = false) Long exhibitorId,
            @RequestParam(required = false) String status) {
        List<Application> applications = applicationService.searchApplications(exhibitionId, exhibitorId, status);
        return Result.success(applications);
    }

    @GetMapping("/{id}")
    public Result<Application> getApplicationById(@PathVariable Long id) {
        Application application = applicationService.getApplicationById(id);
        return application != null ? Result.success(application) : Result.error("申请不存在");
    }

    @PostMapping
    @RequireRole({"EXHIBITOR"})
    public Result<Application> createApplication(@RequestBody Application application) {
        try {
            Application created = applicationService.createApplication(application);
            return Result.success(created);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @RequireRole({"EXHIBITOR"})
    public Result<Application> updateApplication(@PathVariable Long id, @RequestBody Application application) {
        try {
            Application updated = applicationService.updateApplication(id, application);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/approve")
    @RequireRole({"ADMIN"})
    public Result<Application> approveApplication(@PathVariable Long id,
                                                   @RequestParam Long reviewedBy,
                                                   @RequestParam(required = false) String feedback,
                                                   @RequestParam(required = false) Long boothId) {
        try {
            Application approved = applicationService.approveApplication(id, reviewedBy, feedback, boothId);
            return Result.success(approved);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/reject")
    @RequireRole({"ADMIN"})
    public Result<Application> rejectApplication(@PathVariable Long id,
                                                  @RequestParam Long reviewedBy,
                                                  @RequestParam(required = false) String feedback) {
        try {
            Application rejected = applicationService.rejectApplication(id, reviewedBy, feedback);
            return Result.success(rejected);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/{id}/cancel")
    @RequireRole({"EXHIBITOR"})
    public Result<Application> cancelApplication(@PathVariable Long id,
                                                  @AuthenticationPrincipal UserDetails userDetails) {
        try {
            if (userDetails == null) {
                return Result.error("未登录");
            }
            // 这里简化处理，实际应该从用户详情中获取 exhibitorId
            Application cancelled = applicationService.cancelApplication(id, 1L);
            return Result.success(cancelled);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @RequireRole({"ADMIN"})
    public Result<Void> deleteApplication(@PathVariable Long id) {
        try {
            applicationService.deleteApplication(id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
