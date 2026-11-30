package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动报名
 */
@Data
public class Signup {
    private Integer id;
    private Integer activityId;
    private Integer userId;
    private String name;
    private String phone;
    private String remark;
    private Integer status;
    private LocalDateTime createTime;
}
