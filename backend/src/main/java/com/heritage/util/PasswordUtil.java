package com.heritage.util;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.BCrypt;

/**
 * 密码加密工具
 * <p>
 * 新密码使用 BCrypt（自动加盐，安全性远高于 MD5）；登录时兼容历史遗留的 MD5 密码，
 * 保证切换加密方式后老账号仍可正常登录。
 */
public class PasswordUtil {

    private PasswordUtil() {
    }

    /** 生成 BCrypt 密码（每次自动生成随机盐） */
    public static String encode(String rawPassword) {
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt());
    }

    /** 校验密码：BCrypt 优先，历史 MD5 兜底 */
    public static boolean matches(String rawPassword, String storedPassword) {
        if (rawPassword == null || storedPassword == null || storedPassword.isEmpty()) {
            return false;
        }
        // 旧数据是 32 位十六进制 MD5，直接按 MD5 比对兼容登录
        if (isMd5(storedPassword)) {
            return SecureUtil.md5(rawPassword).equalsIgnoreCase(storedPassword);
        }
        try {
            return BCrypt.checkpw(rawPassword, storedPassword);
        } catch (Exception e) {
            // 非法哈希串，直接判定不匹配
            return false;
        }
    }

    /** 判断字符串是否为 32 位十六进制 MD5 */
    public static boolean isMd5(String s) {
        return s != null && s.matches("^[0-9a-fA-F]{32}$");
    }
}
