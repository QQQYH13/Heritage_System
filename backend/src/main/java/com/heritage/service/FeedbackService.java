package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.common.PageResult;
import com.heritage.entity.Feedback;
import com.heritage.mapper.FeedbackMapper;
import com.heritage.util.UserContext;
import com.heritage.vo.FeedbackVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 意见反馈业务
 */
@Service
public class FeedbackService {

    @Resource
    private FeedbackMapper feedbackMapper;

    public void add(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new BusinessException(500, "反馈内容不能为空");
        }
        Feedback feedback = new Feedback();
        feedback.setUserId(UserContext.getUserId());
        feedback.setContent(content);
        feedbackMapper.insert(feedback);
    }

    public PageResult<FeedbackVO> page(Integer status, Integer page, Integer size) {
        int p = page == null || page < 1 ? 1 : page;
        int s = size == null || size < 1 ? 10 : size;
        int offset = (p - 1) * s;
        long total = feedbackMapper.countPage(status);
        List<FeedbackVO> list = feedbackMapper.selectPage(status, offset, s);
        return new PageResult<>(total, list);
    }

    public List<FeedbackVO> myList() {
        return feedbackMapper.selectByUserId(UserContext.getUserId());
    }

    public void reply(Integer id, String reply) {
        feedbackMapper.reply(id, reply);
    }
}
