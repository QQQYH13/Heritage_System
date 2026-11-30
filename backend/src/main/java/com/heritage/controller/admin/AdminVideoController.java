package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import com.heritage.entity.Video;
import com.heritage.service.VideoService;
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
 * 管理端视频
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/video")
public class AdminVideoController {

    @Resource
    private VideoService videoService;

    @GetMapping("/list")
    public Result list() {
        return Result.success(videoService.list());
    }

    @PostMapping("/add")
    public Result add(@RequestBody Video video) {
        videoService.add(video);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Video video) {
        videoService.update(video);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        videoService.delete(id);
        return Result.success();
    }
}
