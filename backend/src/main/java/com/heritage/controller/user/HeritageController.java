package com.heritage.controller.user;

import com.heritage.common.Result;
import com.heritage.service.HeritageService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端文化遗产
 */
@RestController
@RequestMapping("/api/user/heritage")
public class HeritageController {

    @Resource
    private HeritageService heritageService;

    @GetMapping("/list")
    public Result list(@RequestParam(required = false) Integer categoryId,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        return Result.success(heritageService.page(categoryId, keyword, 1, page, size));
    }

    @GetMapping("/{id}")
    public Result detail(@PathVariable Integer id) {
        return Result.success(heritageService.detail(id));
    }
}
