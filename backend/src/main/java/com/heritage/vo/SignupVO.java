package com.heritage.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动报名（含活动标题、报名用户信息）
 */
@Data
public class SignupVO {
    private Integer id;
    private Integer activityId;
    private Integer userId;
    private String name;
    private String phone;
    private String remark;
    private Integer status;
    private LocalDateTime createTime;
    private String activityTitle;
    private String username;
    private String nickname;
}
