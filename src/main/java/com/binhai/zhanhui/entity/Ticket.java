package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 门票实体
 */
@Data
public class Ticket {
    private Long id;
    private Long customerId;
    private Long exhibitionId;
    private String ticketNumber;
    private String qrCode;
    private String status;
    private LocalDateTime issuedAt;
    private LocalDateTime usedAt;
}
