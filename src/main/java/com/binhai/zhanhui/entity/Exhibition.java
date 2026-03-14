package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 展会实体
 */
@Data
public class Exhibition {
    private Long id;
    private String name;
    private String theme;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private String location;
    private String address;
    private Double latitude;
    private Double longitude;
    private String scale;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
