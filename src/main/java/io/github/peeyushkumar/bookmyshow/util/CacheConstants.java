package io.github.peeyushkumar.bookmyshow.util;

import java.time.Duration;

public final class CacheConstants {
    private CacheConstants(){}

    /**
     * Movie cache will expire after 10 minutes.
     */
    public static final Duration MOVIE_CACHE_TTL = Duration.ofMinutes(10);

}
