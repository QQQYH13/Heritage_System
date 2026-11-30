package com.heritage.controller.user;

import com.heritage.annotation.RequireLogin;
import com.heritage.common.Result;
import com.heritage.dto.LoginDTO;
import com.heritage.dto.RegisterDTO;
import com.heritage.entity.User;
import com.heritage.service.UserService;
import com.heritage.util.UserContext;
import com.heritage.vo.LoginVO;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户认证
 */
@RestController
@RequestMapping("/api/user")
public class UserAuthController {

    @Resource
    private UserService userService;

    @PostMapping("/login")
    public Result login(@Valid @RequestBody LoginDTO dto) {
        return Result.success("登录成功", userService.login(dto));
    }

    @PostMapping("/register")
    public Result register(@Valid @RequestBody RegisterDTO dto) {
        userService.register(dto);
        return Result.success("注册成功", null);
    }

    @RequireLogin
    @GetMapping("/info")
    public Result info() {
        User user = userService.getById(UserContext.getUserId());
        LoginVO vo = new LoginVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setName(user.getNickname());
        vo.setAvatar(user.getAvatar());
        vo.setRole("user");
        return Result.success(vo);
    }
}
