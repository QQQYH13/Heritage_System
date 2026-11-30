package com.heritage.vo;

import lombok.Data;

import java.util.List;

/**
 * 管理端看板统计数据
 */
@Data
public class DashboardStatsVO {

    private Long heritageCount;
    private Long categoryCount;
    private Long newsCount;
    private Long activityCount;
    private Long signupCount;
    private Long commentCount;
    private Long feedbackCount;
    private Long userCount;

    private Long pendingSignupCount;
    private Long pendingFeedbackCount;

    /** 非遗分类分布 */
    private List<NameValueVO> categoryDist;
    /** 非遗级别分布 */
    private List<NameValueVO> levelDist;
    /** 浏览量 TOP5 非遗 */
    private List<NameValueVO> topHeritage;
    /** 报名状态分布 */
    private List<NameValueVO> signupDist;
}
