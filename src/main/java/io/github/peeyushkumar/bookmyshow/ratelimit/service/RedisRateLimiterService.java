package io.github.peeyushkumar.bookmyshow.ratelimit.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.BucketConfiguration;
import io.github.bucket4j.ConsumptionProbe;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.distributed.proxy.RemoteBucketBuilder;
import io.github.peeyushkumar.bookmyshow.ratelimit.util.RateLimitKeys;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;


@Service
@ConditionalOnProperty(
        name = "rate-limit.storage",
        havingValue = "redis"
)
public class RedisRateLimiterService implements RateLimiterService {

    private final ProxyManager<String> proxyManager;
    private final BucketConfiguration bucketConfiguration;

    public RedisRateLimiterService(
            ProxyManager<String> proxyManager,
            BucketConfiguration bucketConfiguration
    ) {
        this.proxyManager = proxyManager;
        this.bucketConfiguration = bucketConfiguration;
    }

    @Override
    public boolean allowRequest(String clientIp) {

        System.out.println("Check allow request in Redis service...");

        String key = RateLimitKeys.global(clientIp);

        RemoteBucketBuilder<String> builder = proxyManager.builder();

        var bucket = builder.build(
                key,
                () -> bucketConfiguration
        );

        ConsumptionProbe probe =
                bucket.tryConsumeAndReturnRemaining(1);

        return probe.isConsumed();
    }
}