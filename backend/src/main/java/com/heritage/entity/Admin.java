package com.heritage.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 管理员
 */
@Data
public class Admin {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private String avatar;
    private String phone;
    private String email;
    private String role;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
