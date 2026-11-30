package com.heritage.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 评论（含用户昵称、非遗名称）
 */
@Data
public class CommentVO {
    private Integer id;
    private Integer userId;
    private Integer heritageId;
    private String content;
    private Integer status;
    private LocalDateTime createTime;
    private String username;
    private String nickname;
    private String avatar;
    private String heritageName;
}
