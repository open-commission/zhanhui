package com.binhai.zhanhui.service;

import com.binhai.zhanhui.dto.DashboardStats;
import com.binhai.zhanhui.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 数据统计服务
 */
@Service
public class DashboardService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ExhibitionMapper exhibitionMapper;

    @Autowired
    private BoothMapper boothMapper;

    @Autowired
    private ApplicationMapper applicationMapper;

    @Autowired
    private AppointmentMapper appointmentMapper;

    @Autowired
    private TicketMapper ticketMapper;

    public DashboardStats getDashboardStats() {
        DashboardStats stats = new DashboardStats();

        // 用户统计
        stats.setUserCount((long) userMapper.selectAll().size());

        // 展会统计
        stats.setExhibitionCount((long) exhibitionMapper.selectAll().size());

        // 展位统计
        stats.setBoothCount((long) boothMapper.selectByCondition(null, null, null).size());

        // 申请统计
        stats.setApplicationCount((long) applicationMapper.selectAll().size());

        // 预约统计 - 使用 searchAppointments 获取所有
        stats.setAppointmentCount((long) appointmentMapper.selectByCondition(null, null, null).size());

        // 门票统计 - 使用 getTicketsByExhibitionId 获取所有
        stats.setTicketCount((long) ticketMapper.selectByExhibitionId(null).size());

        // 展位状态统计
        DashboardStats.BoothStatus boothStatus = new DashboardStats.BoothStatus();
        boothStatus.setAvailable((long) boothMapper.selectByCondition(null, "AVAILABLE", null).size());
        boothStatus.setLocked((long) boothMapper.selectByCondition(null, "LOCKED", null).size());
        boothStatus.setRented((long) boothMapper.selectByCondition(null, "RENTED", null).size());
        stats.setBoothStatus(boothStatus);

        // 申请状态统计
        DashboardStats.ApplicationStatus applicationStatus = new DashboardStats.ApplicationStatus();
        applicationStatus.setPending((long) applicationMapper.selectByCondition(null, null, "PENDING").size());
        applicationStatus.setApproved((long) applicationMapper.selectByCondition(null, null, "APPROVED").size());
        applicationStatus.setRejected((long) applicationMapper.selectByCondition(null, null, "REJECTED").size());
        stats.setApplicationStatus(applicationStatus);

        return stats;
    }
}
