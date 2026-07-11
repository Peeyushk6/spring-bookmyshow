package io.github.peeyushkumar.bookmyshow.ratelimit.config;

import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.lettuce.core.codec.ByteArrayCodec;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
@Configuration
public class RedisBucketConfig {

    @Value("${spring.data.redis.host}")
    private String host;

    @Value("${spring.data.redis.port}")
    private int port;

    @Bean
    public RedisClient redisClient() {
        return RedisClient.create(
                "redis://" + host + ":" + port
        );
    }


    @Bean
    public StatefulRedisConnection<String, byte[]> redisConnection(
            RedisClient redisClient) {

        RedisCodec<String, byte[]> codec =
                RedisCodec.of(StringCodec.UTF8, ByteArrayCodec.INSTANCE);

        return redisClient.connect(codec);
    }


    /*The ProxyManager is responsible for:

    Get bucket from Redis

    If missing
      ↓
    Create bucket

    Else
      ↓
    Load bucket

    Call tryConsume()

    Write updated state back to Redis

    So ProxyManager acts as the bridge between your application and Redis.*/

    @Bean
    public ProxyManager<String> proxyManager(
            StatefulRedisConnection<String, byte[]> connection) {

        return LettuceBasedProxyManager
                .builderFor(connection)
                .build();
    }

}
