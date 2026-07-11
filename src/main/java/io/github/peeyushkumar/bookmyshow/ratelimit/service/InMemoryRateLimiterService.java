package io.github.peeyushkumar.bookmyshow.ratelimit.service;

import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.Bucket;
import io.github.peeyushkumar.bookmyshow.ratelimit.RateLimitProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor //Construtor initialization
@ConditionalOnProperty(
        name = "rate-limit.storage",
        havingValue = "memory",
        matchIfMissing = true
)
public class InMemoryRateLimiterService implements RateLimiterService {

    private final RateLimitProperties properties;

    private final ConcurrentHashMap<String, Bucket> buckets =
            new ConcurrentHashMap<>();

    private final Bandwidth bandwidth;

    @Override
    public boolean allowRequest(String clientIp){
        System.out.println("Check allow request in InMemory service......");

        Bucket bucket = buckets.computeIfAbsent(
                clientIp,
                ip -> createBucket()
        );

        return bucket.tryConsume(1);
    }
/**
    Why computeIfAbsent()?
    This is something interviewers love.
            Bad:
            if(map.containsKey(ip)){
    ...
    }else{
    ...
    }
    Two threads can create two buckets simultaneously.
            Good:
    computeIfAbsent()
    It's atomic.
    Thread-safe.
    Exactly what ConcurrentHashMap was designed for.
    **/
    public Bucket createBucket(){
        System.out.println(properties.getCapacity());
        System.out.println(properties.getRefillTokens());
        System.out.println(properties.getRefillDurationMinutes());


        return Bucket.builder()
                .addLimit(bandwidth)
                .build();
    }
}
