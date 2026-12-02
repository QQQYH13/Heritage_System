package com.heritage.service;

import com.heritage.common.BusinessException;
import com.heritage.dto.LoginDTO;
import com.heritage.entity.Admin;
import com.heritage.mapper.AdminMapper;
import com.heritage.util.JwtUtil;
import com.heritage.util.PasswordUtil;
import com.heritage.vo.LoginVO;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * 管理员业务
 */
@Service
public class AdminService {

    @Resource
    private AdminMapper adminMapper;

    @Resource
    private LoginAttemptService loginAttemptService;

    public LoginVO login(LoginDTO dto) {
        String key = "admin:" + dto.getUsername();
        loginAttemptService.checkLocked(key);

        Admin admin = adminMapper.selectByUsername(dto.getUsername());
        if (admin == null || !PasswordUtil.matches(dto.getPassword(), admin.getPassword())) {
            loginAttemptService.onFailure(key);
            throw new BusinessException(500, "账号或密码错误");
        }
        if (admin.getStatus() != null && admin.getStatus() == 0) {
            throw new BusinessException(500, "账号已被禁用");
        }
        loginAttemptService.onSuccess(key);

        LoginVO vo = new LoginVO();
        vo.setId(admin.getId());
        vo.setUsername(admin.getUsername());
        vo.setName(admin.getName());
        vo.setAvatar(admin.getAvatar());
        vo.setRole(admin.getRole());
        vo.setToken(JwtUtil.createToken(admin.getId(), admin.getUsername(), admin.getRole()));
        return vo;
    }
}
