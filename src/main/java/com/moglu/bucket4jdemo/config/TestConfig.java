package com.moglu.bucket4jdemo.config;

import com.moglu.bucket4jdemo.model.constants.ClientPlan;
import com.moglu.bucket4jdemo.repository.RedisRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TestConfig {

    private final RedisRepository redisRepository;

    public TestConfig(RedisRepository redisRepository) {
        this.redisRepository = redisRepository;
    }

    // Dummy data for demo test
    @PostConstruct
    public void loadApiKeys() {
        redisRepository.set("F-1", ClientPlan.FREE.name());
        redisRepository.set("C-1", ClientPlan.CLASSIC.name());
        redisRepository.set("P-1", ClientPlan.PREMIUM.name());
    }
}
