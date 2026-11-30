package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 收藏
 */
@Data
public class Favorite {
    private Integer id;
    private Integer userId;
    private Integer heritageId;
    private LocalDateTime createTime;
}
