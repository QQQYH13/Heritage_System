package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 通知公告
 */
@Data
public class Notice {
    private Integer id;
    private String title;
    private String content;
    private String cover;
    private Integer status;
    private LocalDateTime createTime;
}
