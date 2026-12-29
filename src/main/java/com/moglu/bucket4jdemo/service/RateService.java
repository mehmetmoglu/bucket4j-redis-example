package com.moglu.bucket4jdemo.service;

import com.moglu.bucket4jdemo.model.response.RateResponse;
import com.moglu.bucket4jdemo.repository.RedisRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class RateService {

    private final RedisRepository redisRepository;

    public RateService(RedisRepository redisRepository) {
        this.redisRepository = redisRepository;
    }

    public RateResponse getCurrentRate() {
        final var randomRate = ThreadLocalRandom.current().nextDouble(10.0, 30.0);
        final var nextRate = BigDecimal.valueOf(randomRate).setScale(2, RoundingMode.HALF_UP);

        final var currentRate = Optional
                .ofNullable(redisRepository.setAndGet("rates:current", String.valueOf(nextRate)))
                .orElse(String.valueOf(nextRate));

        return new RateResponse("current", Double.valueOf(currentRate));
    }
}
