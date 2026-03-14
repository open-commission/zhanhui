package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 展品实体
 */
@Data
public class Product {
    private Long id;
    private Long exhibitorId;
    private Long exhibitionId;
    private String name;
    private String description;
    private String images;
    private String category;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
