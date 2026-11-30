package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 普通用户
 */
@Data
public class User {
    private Integer id;
    private String username;
    private String password;
    private String nickname;
    private String avatar;
    private String phone;
    private String email;
    private Integer sex;
    private Integer status;
    private LocalDateTime createTime;
}
