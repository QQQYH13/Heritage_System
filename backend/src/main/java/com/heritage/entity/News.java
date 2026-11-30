package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 资讯
 */
@Data
public class News {
    private Integer id;
    private String title;
    private String cover;
    private String summary;
    private String content;
    private String author;
    private Integer views;
    private Integer status;
    private LocalDateTime createTime;
}
