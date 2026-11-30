package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.Activity;
import com.heritage.entity.Signup;
import com.heritage.mapper.ActivityMapper;
import com.heritage.mapper.SignupMapper;
import com.heritage.util.UserContext;
import com.heritage.vo.SignupVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 活动报名业务
 */
@Service
public class SignupService {

    @Resource
    private SignupMapper signupMapper;

    @Resource
    private ActivityMapper activityMapper;

    @Transactional(rollbackFor = Exception.class)
    public void signup(Integer activityId, String name, String phone, String remark) {
        Integer userId = UserContext.getUserId();
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null || (activity.getStatus() != null && activity.getStatus() == 0)) {
            throw new BusinessException(500, "活动不存在或已下架");
        }
        if (signupMapper.selectByActivityAndUser(activityId, userId) != null) {
            throw new BusinessException(500, "您已报名该活动");
        }
        if (activity.getCapacity() != null && activity.getCapacity() > 0
                && activity.getSignupCount() != null && activity.getSignupCount() >= activity.getCapacity()) {
            throw new BusinessException(500, "活动名额已满");
        }
        Signup signup = new Signup();
        signup.setActivityId(activityId);
        signup.setUserId(userId);
        signup.setName(name);
        signup.setPhone(phone);
        signup.setRemark(remark);
        signupMapper.insert(signup);
        activityMapper.increaseSignupCount(activityId);
    }

    public PageResult<SignupVO> page(Integer activityId, Integer status, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = signupMapper.countPage(activityId, status);
        List<SignupVO> list = signupMapper.selectPage(activityId, status, offset, s);
        return new PageResult<>(total, list);
    }

    public List<SignupVO> mySignups() {
        return signupMapper.selectByUserId(UserContext.getUserId());
    }

    public void review(Integer id, Integer status) {
        signupMapper.updateStatus(id, status);
    }
}
