package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.service.FeedbackService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端意见反馈
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/feedback")
public class AdminFeedbackController {

    @Resource
    private FeedbackService feedbackService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer status,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(feedbackService.page(status, page, size));
    }

    @PutMapping("/{id}/reply")
    public Result reply(@PathVariable Integer id, @RequestParam String reply) {
        feedbackService.reply(id, reply);
        return Result.success();
    }
}
