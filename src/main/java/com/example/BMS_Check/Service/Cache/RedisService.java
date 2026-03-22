package com.example.BMS_Check.Service.Cache;

import java.util.Set;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class RedisService implements CacheService {

    private final StringRedisTemplate stringRedisTemplate;

    public RedisService(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Override
    public void acquireLock(String key, Object value) {
        stringRedisTemplate.opsForValue().setIfAbsent(key, (String)value);
    }

    @Override
    public Object get(String key) {
        return stringRedisTemplate.opsForValue().get(key);
    }

    @Override
    public void delete(String key) {
        stringRedisTemplate.delete(key);
    }

    @Override
    public void getAllKeysAndValues() {
        Set setElement = stringRedisTemplate.keys("*");
        for (Object key : setElement) {
            System.out.println("Key +" + key + " Value +" + stringRedisTemplate.opsForValue().get(key));
        }
    }

}
