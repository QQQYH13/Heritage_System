package com.heritage.vo;

import lombok.Data;

/**
 * 登录返回结果
 */
@Data
public class LoginVO {
    private Integer id;
    private String username;
    private String name;
    private String avatar;
    private String role;
    private String token;
}
