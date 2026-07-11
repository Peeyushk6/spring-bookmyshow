package io.github.peeyushkumar.bookmyshow.ratelimit.config;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.BucketConfiguration;
import io.github.peeyushkumar.bookmyshow.ratelimit.RateLimitProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;


@Configuration
@RequiredArgsConstructor
public class RateLimitConfig {

    private final RateLimitProperties properties;

    @Bean
    public BucketConfiguration bucketConfiguration() {

        Bandwidth bandwidth = Bandwidth.builder()
                .capacity(properties.getCapacity())
                .refillGreedy(
                        properties.getRefillTokens(),
                        Duration.ofMinutes(properties.getRefillDurationMinutes())
                )
                .build();

        return BucketConfiguration.builder()
                .addLimit(bandwidth)
                .build();
    }
}