package com.heritage.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 意见反馈（含用户昵称）
 */
@Data
public class FeedbackVO {
    private Integer id;
    private Integer userId;
    private String content;
    private String reply;
    private LocalDateTime replyTime;
    private Integer status;
    private LocalDateTime createTime;
    private String username;
    private String nickname;
}
