package com.heritage.controller.user;

import com.heritage.annotation.RequireLogin;
import com.heritage.common.Result;
import com.heritage.service.FeedbackService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端意见反馈
 */
@RestController
@RequestMapping("/api/user/feedback")
public class FeedbackController {

    @Resource
    private FeedbackService feedbackService;

    @RequireLogin
    @PostMapping("/add")
    public Result add(@RequestParam String content) {
        feedbackService.add(content);
        return Result.success();
    }

    @RequireLogin
    @GetMapping("/list")
    public Result list() {
        return Result.success(feedbackService.myList());
    }
}
