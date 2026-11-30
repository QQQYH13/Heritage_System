package com.heritage.service;

import com.heritage.mapper.StatsMapper;
import com.heritage.vo.DashboardStatsVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 统计服务
 */
@Service
public class StatsService {

    @Resource
    private StatsMapper statsMapper;

    public DashboardStatsVO dashboard() {
        DashboardStatsVO vo = new DashboardStatsVO();
        vo.setHeritageCount(statsMapper.countHeritage());
        vo.setCategoryCount(statsMapper.countCategory());
        vo.setNewsCount(statsMapper.countNews());
        vo.setActivityCount(statsMapper.countActivity());
        vo.setSignupCount(statsMapper.countSignup());
        vo.setCommentCount(statsMapper.countComment());
        vo.setFeedbackCount(statsMapper.countFeedback());
        vo.setUserCount(statsMapper.countUser());
        vo.setPendingSignupCount(statsMapper.countPendingSignup());
        vo.setPendingFeedbackCount(statsMapper.countPendingFeedback());
        vo.setCategoryDist(statsMapper.categoryDist());
        vo.setLevelDist(statsMapper.levelDist());
        vo.setTopHeritage(statsMapper.topHeritage());
        vo.setSignupDist(statsMapper.signupDist());
        return vo;
    }
}
