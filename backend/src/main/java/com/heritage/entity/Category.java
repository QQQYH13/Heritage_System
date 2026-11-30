package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 非遗分类
 */
@Data
public class Category {
    private Integer id;
    private String name;
    private String description;
    private Integer sort;
    private LocalDateTime createTime;
}
