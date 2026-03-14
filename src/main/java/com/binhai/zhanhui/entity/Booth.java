package com.binhai.zhanhui.entity;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 展位实体
 */
@Data
public class Booth {
    private Long id;
    private Long exhibitionId;
    private String boothNumber;
    private Double area;
    private String region;
    private String floorPlan;
    private String status;
    private BigDecimal price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
