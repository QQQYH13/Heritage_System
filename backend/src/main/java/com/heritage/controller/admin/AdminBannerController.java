package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.entity.Banner;
import com.heritage.service.BannerService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理端轮播图
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/banner")
public class AdminBannerController {

    @Resource
    private BannerService bannerService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(bannerService.list());
    }

    @PostMapping("/add")
    public Result add(@RequestBody Banner banner) {
        bannerService.add(banner);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Banner banner) {
        bannerService.update(banner);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        bannerService.delete(id);
        return Result.success();
    }
}
