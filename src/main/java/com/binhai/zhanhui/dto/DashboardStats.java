package com.binhai.zhanhui.dto;

import lombok.Data;

/**
 * 数据统计 DTO
 */
@Data
public class DashboardStats {
    private Long userCount;
    private Long exhibitionCount;
    private Long boothCount;
    private Long applicationCount;
    private Long appointmentCount;
    private Long ticketCount;
    private BoothStatus boothStatus;
    private ApplicationStatus applicationStatus;

    @Data
    public static class BoothStatus {
        private Long available;
        private Long locked;
        private Long rented;
    }

    @Data
    public static class ApplicationStatus {
        private Long pending;
        private Long approved;
        private Long rejected;
    }
}
