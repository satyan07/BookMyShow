package com.example.BMS_Check.Service.Cache;

import org.springframework.stereotype.Service;

@Service
public interface CacheService {

    void acquireLock(String key, Object value);

    Object get(String key);

    void delete(String key);

    void deleteAll();

    public void getAllKeysAndValues();

}
