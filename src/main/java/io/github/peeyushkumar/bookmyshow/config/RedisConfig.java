package io.github.peeyushkumar.bookmyshow.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {
    //No. Spring primarily resolves dependencies by type. Bean names become important only when there are multiple beans of the same type.

    @Bean
    public RedisTemplate<String, Object> abcxyz(RedisConnectionFactory connectionFactory){ //first we kept redisTemplate but to demonstrate how it works
        RedisTemplate<String, Object> template = new RedisTemplate<>();

        template.setConnectionFactory(connectionFactory);

        //Keys will be stored as a readable strings
        template.setKeySerializer((new StringRedisSerializer()));

        //Values will be stored as JSON
        template.setValueSerializer(new GenericJackson2JsonRedisSerializer());

        //Hash Keys
        template.setHashKeySerializer(new StringRedisSerializer());

        template.afterPropertiesSet();

        return template;
    }
}
