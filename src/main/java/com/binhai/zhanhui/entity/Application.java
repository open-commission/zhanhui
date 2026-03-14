package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 参展申请实体
 */
@Data
public class Application {
    private Long id;
    private Long exhibitionId;
    private Long exhibitorId;
    private Long boothId;
    private String companyName;
    private String businessLicense;
    private String introduction;
    private String status;
    private String feedback;
    private LocalDateTime appliedAt;
    private LocalDateTime reviewedAt;
    private Long reviewedBy;
}
