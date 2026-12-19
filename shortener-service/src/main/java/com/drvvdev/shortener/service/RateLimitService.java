package com.drvvdev.shortener.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.dao.QueryTimeoutException;

@Service
@RequiredArgsConstructor
public class RateLimitService {
    private final StringRedisTemplate redisTemplate;
    public boolean isRateLimited(String ip) {
        String key = "rate_limit:" + ip;
        try {
            Long count = redisTemplate.opsForValue().increment(key);
            if (count == 1) {
                redisTemplate.expire(key, Duration.ofSeconds(60));
            }
            return count > 10;

        } catch (RedisConnectionFailureException | QueryTimeoutException e) {
            return false;
        }

    }
}
