package com.moglu.bucket4jdemo.config;

import io.github.bucket4j.distributed.ExpirationAfterWriteStrategy;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.redis.lettuce.Bucket4jLettuce;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.ByteArrayCodec;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class RedisConfig {

    @Bean
    public RedisClient redisClient() {
        final var redisURI = RedisURI.builder()
                .withHost("localhost")
                .withPort(6379)
                .build();

        return RedisClient.create(redisURI);
    }

    @Bean
    public StatefulRedisConnection<String, String> redisConnection(RedisClient redisClient) {
        return redisClient.connect();
    }

    @Bean
    public ProxyManager<String> proxyManager(RedisClient redisClient) {
        final var codec = RedisCodec.of(StringCodec.UTF8, ByteArrayCodec.INSTANCE);
        final var connection = redisClient.connect(codec);

        final var expirationStrategy = ExpirationAfterWriteStrategy.basedOnTimeForRefillingBucketUpToMax(Duration.ofMinutes(1));

        return Bucket4jLettuce
                .casBasedBuilder(connection)
                .expirationAfterWrite(expirationStrategy)
                .build();
    }
}
