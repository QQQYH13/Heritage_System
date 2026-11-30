package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.service.StatsService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端统计
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/stats")
public class StatsController {

    @Resource
    private StatsService statsService;

    @GetMapping("/dashboard")
    public Result dashboard() {
        return Result.success(statsService.dashboard());
    }
}
