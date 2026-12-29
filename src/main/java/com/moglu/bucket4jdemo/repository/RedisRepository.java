package com.moglu.bucket4jdemo.repository;

import io.lettuce.core.api.StatefulRedisConnection;
import org.springframework.stereotype.Repository;

@Repository
public class RedisRepository {

    private final StatefulRedisConnection<String, String> redisConnection;

    public RedisRepository(StatefulRedisConnection<String, String> redisConnection) {
        this.redisConnection = redisConnection;
    }

    public String setAndGet(String key, String value) {
        return redisConnection.sync().setGet(key, value);
    }

    public void set(String key, String value) {
        redisConnection.sync().set(key, value);
    }

    public String get(String key) {
        return redisConnection.sync().get(key);
    }
}
