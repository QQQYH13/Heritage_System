package com.heritage.controller.admin;

import com.heritage.common.Result;
import com.heritage.dto.LoginDTO;
import com.heritage.service.AdminService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 管理员登录
 */
@RestController
@RequestMapping("/api/admin")
public class AdminAuthController {

    @Resource
    private AdminService adminService;

    @PostMapping("/login")
    public Result login(@Valid @RequestBody LoginDTO dto) {
        return Result.success("登录成功", adminService.login(dto));
    }
}
