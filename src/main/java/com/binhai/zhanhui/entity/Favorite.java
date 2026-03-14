package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 收藏实体
 */
@Data
public class Favorite {
    private Long id;
    private Long customerId;
    private Long exhibitorId;
    private Long productId;
    private LocalDateTime createdAt;
}
