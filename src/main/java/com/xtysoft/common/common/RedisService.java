package com.xtysoft.common.common;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.xtysoft.common.constance.BaseRedisKey;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisService {

    @Resource
    private   RedisTemplate<String, Object> redisTemplate;
    
    /**
     * 标记转账记录正在处理中
     */
    public void markTransferProcessing( String tableName ) {
        String key = BaseRedisKey.getTransferProcessingKey();
        redisTemplate.opsForHash().putIfAbsent(key, tableName, "1");
    }
    
    /**
     * 检查转账记录是否正在处理
     */
    public boolean isTransferProcessing(  String tableName ) {
        String key = BaseRedisKey.getTransferProcessingKey();
        return Boolean.TRUE.equals(redisTemplate.opsForHash().hasKey(key, tableName));
    }
    
    /**
     * 移除处理中的转账记录标记
     */
    public void removeTransferProcessing( String tableName ) {

        String key = BaseRedisKey.getTransferProcessingKey();
        redisTemplate.opsForHash().delete(key, tableName);
    }
    

    
    /**
     * 获取并设置处理锁，返回是否获取成功
     */
    public boolean acquireTransferLock(String chainName, String tableName, long timeoutSeconds) {
        String key = BaseRedisKey.getTransferLockKey(chainName, tableName);
        return Boolean.TRUE.equals(redisTemplate.opsForValue()
                .setIfAbsent(key, "1", timeoutSeconds, TimeUnit.SECONDS));
    }
    
    /**
     * 释放处理锁
     */
    public void releaseTransferLock(String chainName, String tableName) {
        String key = BaseRedisKey.getTransferLockKey(chainName, tableName);
        redisTemplate.delete(key);
    }
} 