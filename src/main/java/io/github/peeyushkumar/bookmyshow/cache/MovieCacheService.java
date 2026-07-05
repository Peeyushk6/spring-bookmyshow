package io.github.peeyushkumar.bookmyshow.cache;
import io.github.peeyushkumar.bookmyshow.model.Movie;
import io.github.peeyushkumar.bookmyshow.util.RedisKeys;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.time.Duration;

@Service
public class MovieCacheService {

    private static final Duration MOVIE_CACHE_TTL = Duration.ofMinutes(10);
    private final RedisTemplate<String, Object> redisTemplate;
    public MovieCacheService(RedisTemplate<String,Object> redisTemplate){
        this.redisTemplate = redisTemplate;
    }
    /**
     * Stores a movie in Redis with a TTL of 10 minutes.
     */
    public void saveMovie(Movie movie){

        redisTemplate.opsForValue().set(
                RedisKeys.movie(movie.getId()),
                movie,
                MOVIE_CACHE_TTL
        );

    }

    /**
     * Retrieves a movie from Redis.
     */
    public Movie getMovie(Long id){
        Object value = redisTemplate
                .opsForValue()
                .get(RedisKeys.movie(id));

        if (value==null)
            return null;

        return (Movie) value;
    }

    /**
     * Deletes a movie from Redis.
     */
    public void deleteMovie(Long id){
        redisTemplate.delete(RedisKeys.movie(id));
    }
}
