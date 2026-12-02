package com.heritage.controller.admin;

import com.heritage.annotation.RequireAdmin;
import com.heritage.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

/**
 * 管理端文件上传（图片 / 视频）
 */
@RequireAdmin
@RestController
@RequestMapping("/api/admin/upload")
public class FileController {

    private static final List<String> ALLOWED_IMAGE_EXT = List.of(
            ".jpg", ".jpeg", ".png", ".gif", ".webp", ".bmp");

    private static final List<String> ALLOWED_VIDEO_EXT = List.of(
            ".mp4", ".webm", ".mov", ".m4v", ".avi", ".mkv", ".flv");

    @Value("${file.upload-path}")
    private String uploadPath;

    @PostMapping
    public Result upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            return Result.error("请选择要上传的文件");
        }
        String original = file.getOriginalFilename();
        String ext = "";
        if (original != null && original.lastIndexOf('.') >= 0) {
            ext = original.substring(original.lastIndexOf('.'));
        }
        String lower = ext.toLowerCase();
        if (!ALLOWED_IMAGE_EXT.contains(lower) && !ALLOWED_VIDEO_EXT.contains(lower)) {
            return Result.error("仅支持图片(jpg/png/gif/webp/bmp)或视频(mp4/webm/mov/avi/mkv)文件");
        }
        // 按日期分目录存储，避免单目录文件过多
        String dateDir = LocalDate.now().toString().replace("-", "/");
        File dir = new File(uploadPath, dateDir);
        if (!dir.exists() && !dir.mkdirs()) {
            return Result.error("创建上传目录失败");
        }
        String filename = UUID.randomUUID().toString().replace("-", "") + ext.toLowerCase();
        file.transferTo(new File(dir, filename));
        return Result.success("/upload/" + dateDir + "/" + filename);
    }
}
