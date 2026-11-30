package com.heritage.controller.user;

import com.heritage.common.Result;
import com.heritage.service.BannerService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端轮播图
 */
@RestController
@RequestMapping("/api/user/banner")
public class BannerController {

    @Resource
    private BannerService bannerService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(bannerService.enabled());
    }
}
