package io.github.peeyushkumar.bookmyshow.ratelimit;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "rate-limit")
public class RateLimitProperties {

    private long capacity;
    private long refillTokens;
    private long refillDurationMinutes;

}