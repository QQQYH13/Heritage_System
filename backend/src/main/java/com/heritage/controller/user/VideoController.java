package com.heritage.controller.user;

import com.heritage.common.Result;
import com.heritage.service.VideoService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户端视频
 */
@RestController
@RequestMapping("/api/user/video")
public class VideoController {

    @Resource
    private VideoService videoService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(videoService.enabled());
    }
}
