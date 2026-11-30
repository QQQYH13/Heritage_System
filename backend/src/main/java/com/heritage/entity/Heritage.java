package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 文化遗产（非遗项目）
 */
@Data
public class Heritage {
    private Integer id;
    private Integer categoryId;
    private String name;
    private String cover;
    private String images;
    private String description;
    private String content;
    private String level;
    private String region;
    private String year;
    private Integer views;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
