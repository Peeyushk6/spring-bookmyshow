package io.github.peeyushkumar.bookmyshow.config;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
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
    public RedisTemplate<String, Object> abcxyz(
            RedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper){ //first we kept redisTemplate but to demonstrate how it works
        RedisTemplate<String, Object> template = new RedisTemplate<>();


        objectMapper.registerModule(new JavaTimeModule());

        ObjectMapper redisObjectMapper = objectMapper.copy();

        redisObjectMapper.activateDefaultTyping(
                BasicPolymorphicTypeValidator.builder()
                        .allowIfSubType(Object.class)
                        .build(),
                ObjectMapper.DefaultTyping.NON_FINAL,
                JsonTypeInfo.As.PROPERTY
        );


        GenericJackson2JsonRedisSerializer serializer =
                new GenericJackson2JsonRedisSerializer(redisObjectMapper);

        template.setConnectionFactory(connectionFactory);

        //Keys will be stored as a readable strings
        template.setKeySerializer((new StringRedisSerializer()));

        //Values will be stored as JSON
        template.setValueSerializer(serializer);

        //Hash Keys
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(serializer);
        template.afterPropertiesSet();

        return template;
    }
}
