package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 留言反馈实体
 */
@Data
public class Feedback {
    private Long id;
    private Long userId;
    private String type;
    private String content;
    private String status;
    private String reply;
    private LocalDateTime repliedAt;
    private LocalDateTime createdAt;
}
