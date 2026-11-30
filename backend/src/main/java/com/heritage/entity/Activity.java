package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动
 */
@Data
public class Activity {
    private Integer id;
    private String title;
    private String cover;
    private String content;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime signupStart;
    private LocalDateTime signupEnd;
    private String location;
    private Integer capacity;
    private Integer signupCount;
    private Integer status;
    private LocalDateTime createTime;
}
