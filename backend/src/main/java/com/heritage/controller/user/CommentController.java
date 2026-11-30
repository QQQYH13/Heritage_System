package com.heritage.controller.user;

import com.heritage.annotation.RequireLogin;
import com.heritage.common.Result;
import com.heritage.service.CommentService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端评论
 */
@RestController
@RequestMapping("/api/user/comment")
public class CommentController {

    @Resource
    private CommentService commentService;

    @GetMapping("/list")
    public Result list(@RequestParam Integer heritageId) {
        return Result.success(commentService.listByHeritage(heritageId));
    }

    @RequireLogin
    @PostMapping("/add")
    public Result add(@RequestParam Integer heritageId, @RequestParam String content) {
        commentService.add(heritageId, content);
        return Result.success();
    }
}
