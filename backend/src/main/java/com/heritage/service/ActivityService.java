package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.Activity;
import com.heritage.mapper.ActivityMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 活动业务
 */
@Service
public class ActivityService {

    @Resource
    private ActivityMapper activityMapper;

    public PageResult<Activity> page(String keyword, Integer status, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = activityMapper.countPage(keyword, status);
        List<Activity> list = activityMapper.selectPage(keyword, status, offset, s);
        return new PageResult<>(total, list);
    }

    public Activity detail(Integer id) {
        Activity activity = activityMapper.selectById(id);
        if (activity == null) {
            throw new BusinessException(404, "活动不存在");
        }
        return activity;
    }

    public void add(Activity activity) {
        if (activity.getSignupCount() == null) {
            activity.setSignupCount(0);
        }
        if (activity.getCapacity() == null) {
            activity.setCapacity(0);
        }
        if (activity.getStatus() == null) {
            activity.setStatus(1);
        }
        activityMapper.insert(activity);
    }

    public void update(Activity activity) {
        activityMapper.update(activity);
    }

    public void delete(Integer id) {
        activityMapper.deleteById(id);
    }

    public void updateStatus(Integer id, Integer status) {
        activityMapper.updateStatus(id, status);
    }
}
