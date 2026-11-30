package com.heritage.controller.user;

import com.heritage.annotation.RequireLogin;
import com.heritage.common.Result;
import com.heritage.service.ActivityService;
import com.heritage.service.SignupService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端活动
 */
@RestController
@RequestMapping("/api/user/activity")
public class ActivityController {

    @Resource
    private ActivityService activityService;

    @Resource
    private SignupService signupService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) String keyword,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(activityService.page(keyword, 1, page, size));
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(activityService.detail(id));
    }

    @RequireLogin
    @PostMapping("/signup")
    public Result signup(@RequestParam Integer activityId,
                         @RequestParam(required = false) String name,
                         @RequestParam(required = false) String phone,
                         @RequestParam(required = false) String remark) {
        signupService.signup(activityId, name, phone, remark);
        return Result.success("报名成功", null);
    }

    @RequireLogin
    @GetMapping("/my-signups")
    public Result mySignups() {
        return Result.success(signupService.mySignups());
    }
}
