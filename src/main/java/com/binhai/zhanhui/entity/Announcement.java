package com.binhai.zhanhui.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 公告实体
 */
@Data
public class Announcement {
    private Long id;
    private String title;
    private String content;
    private Long authorId;
    private LocalDateTime publishedAt;
}
