package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 意见反馈
 */
@Data
public class Feedback {
    private Integer id;
    private Integer userId;
    private String content;
    private String reply;
    private LocalDateTime replyTime;
    private Integer status;
    private LocalDateTime createTime;
}
