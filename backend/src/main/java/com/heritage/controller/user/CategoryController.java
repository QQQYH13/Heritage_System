package com.heritage.controller.user;

import com.heritage.common.Result;
import com.heritage.service.CategoryService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端分类
 */
@RestController
@RequestMapping("/api/user/category")
public class CategoryController {

    @Resource
    private CategoryService categoryService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(categoryService.list());
    }
}
