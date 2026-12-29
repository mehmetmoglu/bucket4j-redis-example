package com.moglu.bucket4jdemo.model.constants;

import io.github.bucket4j.Bandwidth;

import java.time.Duration;

public enum ClientPlan {
    FREE {
        @Override
        public Bandwidth getLimit() {
            return Bandwidth
                    .builder()
                    .capacity(5)
                    .refillGreedy(2, Duration.ofMinutes(1))
                    .build();
        }
    },
    CLASSIC {
        @Override
        public Bandwidth getLimit() {
            return Bandwidth
                    .builder()
                    .capacity(10)
                    .refillGreedy(2, Duration.ofSeconds(5))
                    .build();
        }
    },
    PREMIUM {
        @Override
        public Bandwidth getLimit() {
            return Bandwidth
                    .builder()
                    .capacity(100)
                    .refillGreedy(2, Duration.ofSeconds(1))
                    .build();
        }
    };

    public abstract Bandwidth getLimit();

    public String getBucketKey(String apiKey) {
        return String.format("%s:bucket", apiKey);
    }
}
