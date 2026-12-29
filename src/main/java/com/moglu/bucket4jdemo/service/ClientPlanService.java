package com.moglu.bucket4jdemo.service;

import com.moglu.bucket4jdemo.model.constants.ClientPlan;
import com.moglu.bucket4jdemo.model.exception.ResourceNotFoundException;
import com.moglu.bucket4jdemo.repository.RedisRepository;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClientPlanService {

    private final ProxyManager<String> proxyManager;
    private final RedisRepository redisRepository;

    public ClientPlanService(
            ProxyManager<String> proxyManager,
            RedisRepository redisRepository
    ) {
        this.proxyManager = proxyManager;
        this.redisRepository = redisRepository;
    }

    public Bucket getClientBucket(String apiKey) {
        final var clientPlan = Optional
                .ofNullable(redisRepository.get(apiKey))
                .map(ClientPlan::valueOf)
                .orElseThrow(() -> new ResourceNotFoundException("api.key.not.found"));

        final var bandwidth = clientPlan.getLimit();

        return proxyManager.getProxy(clientPlan.getBucketKey(apiKey), () -> BucketConfiguration.builder().addLimit(bandwidth).build());
    }
}
