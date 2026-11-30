package com.heritage.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 收藏（含非遗项目信息）
 */
@Data
public class FavoriteVO {
    private Integer id;
    private Integer userId;
    private Integer heritageId;
    private LocalDateTime createTime;
    private String heritageName;
    private String cover;
    private String level;
    private String region;
}
