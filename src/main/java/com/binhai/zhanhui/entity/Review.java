package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 评价实体
 */
@Data
public class Review {
    private Long id;
    private Long customerId;
    private Long exhibitorId;
    private Long exhibitionId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
