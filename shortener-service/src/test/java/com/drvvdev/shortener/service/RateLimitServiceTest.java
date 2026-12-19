package com.drvvdev.shortener.service;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class RateLimitServiceTest {
    @Mock

    private StringRedisTemplate redisTemplate;
    @Mock
    private ValueOperations<String, String> valueOperations;
    @InjectMocks
private RateLimitService rateLimitService;
    @Test
    public void shouldAllowFirstRequest() {
        String ip = "127.0.0.1";
        String key = "rate_limit:" + ip;
        Mockito.when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Mockito.when(valueOperations.increment(key)).thenReturn(1L);
        boolean result = rateLimitService.isRateLimited(ip);
        assertFalse(result);
        verify(redisTemplate).expire(key,Duration.ofSeconds(60));
    }
    @Test
    public void shouldAllowTenthRequest() {
        String ip = "127.0.0.1";
        String key = "rate_limit:" + ip;
        Mockito.when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Mockito.when(valueOperations.increment(key)).thenReturn(10L);
        boolean result = rateLimitService.isRateLimited(ip);
        assertFalse(result);
        verify(redisTemplate, never()).expire(key,Duration.ofSeconds(60));

    }
    @Test
    public void shouldBlockEleventhRequest() {
        String ip = "127.0.0.1";
        String key = "rate_limit:" + ip;
        Mockito.when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Mockito.when(valueOperations.increment(key)).thenReturn(11L);
        boolean result = rateLimitService.isRateLimited(ip);
        assertTrue(result);
        verify(redisTemplate, never()).expire(key,Duration.ofSeconds(60));
    }
    @Test
    public void shouldAllowRequestWhenRedisIsUnavailable(){
        String ip = "127.0.0.1";
        String key = "rate_limit:" + ip;
        Mockito.when(redisTemplate.opsForValue()).thenReturn(valueOperations);
        Mockito.when(valueOperations.increment(key))
                .thenThrow(new RedisConnectionFailureException("pizda redisu"));
        boolean result = rateLimitService.isRateLimited(ip);
        assertFalse(result);
        verify(redisTemplate, never()).expire(key,Duration.ofSeconds(60));

    }



}
