package io.github.peeyushkumar.bookmyshow.cache;
import io.github.peeyushkumar.bookmyshow.dto.response.MovieResponse;
import io.github.peeyushkumar.bookmyshow.entity.Movie;
import io.github.peeyushkumar.bookmyshow.util.CacheConstants;
import io.github.peeyushkumar.bookmyshow.util.RedisKeys;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class MovieCacheService {


    private static final Logger logger =
            LoggerFactory.getLogger(MovieCacheService.class);
    private final RedisTemplate<String, Object> redisTemplate;

    public MovieCacheService(RedisTemplate<String,Object> redisTemplate){
        this.redisTemplate = redisTemplate;
    }

    /**
     * Stores a movie in Redis with a TTL of 10 minutes.
     */
    public void save(MovieResponse movie) {
        try {
            redisTemplate.opsForValue().set(
                    RedisKeys.movie(movie.getId()),
                    movie,
                    CacheConstants.MOVIE_CACHE_TTL
            );

            logger.info("Movie cached successfully. movieId={}", movie.getId());

        } catch (Exception ex) {

            logger.warn(
                    "Unable to cache movie. movieId={}",
                    movie.getId(),
                    ex
            );
        }
    }

    /**
     * Retrieves a movie from Redis.
     */
    public Optional<MovieResponse> get(Long movieId) {

        String key = RedisKeys.movie(movieId);

        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) {

            logger.info("Cache MISS. movieId={}", movieId);

            return Optional.empty();
        }

        logger.info("Cache HIT. movieId={}", movieId);

        return Optional.of((MovieResponse) value);
    }

    /**
     * Remove movie from cache.
     */
    public void evict(Long movieId){
        try{
            redisTemplate.delete(RedisKeys.movie(movieId));
            logger.info("Movie evicted from cache. movieId={}",movieId);
        }
        catch (Exception ex){
            logger.warn(
                    "Unable to evict. movieId={}",
                    movieId,
                    ex
            );
        }

    }
}
