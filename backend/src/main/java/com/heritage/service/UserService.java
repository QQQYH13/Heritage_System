package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.dto.LoginDTO;
import com.heritage.dto.RegisterDTO;
import com.heritage.entity.User;
import com.heritage.mapper.UserMapper;
import com.heritage.util.JwtUtil;
import com.heritage.util.PasswordUtil;
import com.heritage.vo.LoginVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 用户业务
 */
@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private LoginAttemptService loginAttemptService;

    public LoginVO login(LoginDTO dto) {
        String key = "user:" + dto.getUsername();
        loginAttemptService.checkLocked(key);

        User user = userMapper.selectByUsername(dto.getUsername());
        if (user == null || !PasswordUtil.matches(dto.getPassword(), user.getPassword())) {
            loginAttemptService.onFailure(key);
            throw new BusinessException(500, "账号或密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException(500, "账号已被禁用");
        }
        loginAttemptService.onSuccess(key);

        LoginVO vo = new LoginVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setName(user.getNickname());
        vo.setAvatar(user.getAvatar());
        vo.setRole("user");
        vo.setToken(JwtUtil.createToken(user.getId(), user.getUsername(), "user"));
        return vo;
    }

    public void register(RegisterDTO dto) {
        if (userMapper.selectByUsername(dto.getUsername()) != null) {
            throw new BusinessException(500, "账号已存在");
        }
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(PasswordUtil.encode(dto.getPassword()));
        user.setNickname(dto.getNickname() == null || dto.getNickname().isEmpty() ? dto.getUsername() : dto.getNickname());
        user.setSex(dto.getSex() == null ? 0 : dto.getSex());
        user.setPhone(dto.getPhone());
        user.setEmail(dto.getEmail());
        userMapper.insert(user);
    }

    public User getById(Integer id) {
        return userMapper.selectById(id);
    }
}
