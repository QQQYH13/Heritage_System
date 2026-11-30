package com.heritage.controller.user;

import com.heritage.annotation.RequireLogin;
import com.heritage.common.Result;
import com.heritage.service.FavoriteService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端收藏
 */
@RequireLogin
@RestController
@RequestMapping("/api/user/favorite")
public class FavoriteController {

    @Resource
    private FavoriteService favoriteService;

    @PostMapping("/add")
    public Result add(@RequestParam Integer heritageId) {
        favoriteService.add(heritageId);
        return Result.success();
    }

    @PostMapping("/remove")
    public Result remove(@RequestParam Integer heritageId) {
        favoriteService.remove(heritageId);
        return Result.success();
    }

    @GetMapping("/check")
    public Result check(@RequestParam Integer heritageId) {
        return Result.success(favoriteService.check(heritageId));
    }

    @GetMapping("/list")
    public Result list() {
        return Result.success(favoriteService.myList());
    }
}
