package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 非遗宣传视频
 */
@Data
public class Video {
    private Integer id;
    private String title;
    private String cover;
    private String url;
    private String description;
    private Integer status;
    private LocalDateTime createTime;
}
