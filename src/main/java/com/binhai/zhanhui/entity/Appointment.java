package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 预约实体
 */
@Data
public class Appointment {
    private Long id;
    private Long customerId;
    private Long exhibitorId;
    private Long exhibitionId;
    private LocalDateTime appointmentTime;
    private String purpose;
    private String status;
    private String feedback;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
