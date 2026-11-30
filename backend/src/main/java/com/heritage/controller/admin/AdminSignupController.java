package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.service.SignupService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端活动报名
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/signup")
public class AdminSignupController {

    @Resource
    private SignupService signupService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer activityId,
                       @RequestParam(required = false) Integer status,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(signupService.page(activityId, status, page, size));
    }

    @PutMapping("/{id}/review")
    public Result review(@PathVariable Integer id, @RequestParam Integer status) {
        signupService.review(id, status);
        return Result.success();
    }
}
