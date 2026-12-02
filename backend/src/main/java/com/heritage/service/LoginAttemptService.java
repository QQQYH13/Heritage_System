package com.heritage.service;

import com.heritage.common.BusinessException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 登录失败限流（防暴力破解）
 * <p>
 * 同一账号连续输错密码达到上限后，锁定一段时间。内存实现，重启后自动清零。
 * 生产环境可替换为 Redis 等集中式存储。
 */
@Service
public class LoginAttemptService {

    /** 连续失败次数上限 */
    private static final int MAX_ATTEMPTS = 5;
    /** 锁定时长（毫秒）：10 分钟 */
    private static final long LOCK_DURATION_MS = 10 * 60 * 1000L;

    private final Map<String, Attempt> attempts = new ConcurrentHashMap<>();

    /** 登录前检查：若处于锁定期则直接拒绝 */
    public void checkLocked(String key) {
        Attempt attempt = attempts.get(key);
        if (attempt != null && attempt.lockedUntil > System.currentTimeMillis()) {
            long leftSeconds = (attempt.lockedUntil - System.currentTimeMillis()) / 1000 + 1;
            throw new BusinessException(500, "登录失败次数过多，请 " + leftSeconds + " 秒后再试");
        }
    }

    /** 登录失败时记录一次 */
    public void onFailure(String key) {
        Attempt attempt = attempts.computeIfAbsent(key, k -> new Attempt());
        attempt.failCount++;
        if (attempt.failCount >= MAX_ATTEMPTS) {
            attempt.lockedUntil = System.currentTimeMillis() + LOCK_DURATION_MS;
            attempt.failCount = 0;
        }
    }

    /** 登录成功后清除计数 */
    public void onSuccess(String key) {
        attempts.remove(key);
    }

    private static class Attempt {
        int failCount;
        long lockedUntil;
    }
}
