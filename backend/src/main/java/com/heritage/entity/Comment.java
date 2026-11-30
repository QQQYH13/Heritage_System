package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论
 */
@Data
public class Comment {
    private Integer id;
    private Integer userId;
    private Integer heritageId;
    private String content;
    private Integer status;
    private LocalDateTime createTime;
}
