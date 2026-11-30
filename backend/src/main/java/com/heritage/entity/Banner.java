package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 轮播图
 */
@Data
public class Banner {
    private Integer id;
    private Integer heritageId;
    private String title;
    private String image;
    private Integer sort;
    private Integer status;
    private LocalDateTime createTime;
}
