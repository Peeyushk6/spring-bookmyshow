package io.github.peeyushkumar.bookmyshow.ratelimit.service;

public interface RateLimiterService {
    boolean allowRequest(String clientIp);
}
