package io.cloudNativeData.fraud;


import nyla.solutions.core.util.Text;
import org.springframework.ai.chat.memory.repository.redis.RedisChatMemoryRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.RedisClient;

import java.time.Duration;

@Configuration
@Profile("valkey")
public class RedisChatMemoryConfig {

    @Value("${spring.application.name:fraud-app}")
    private String applicationName;

    @Value("${spring.ai.chat.memory.repository.redis.host:localhost}")
    private String host;

    @Value("${spring.ai.chat.memory.repository.redis.port:6379}")
    private int port;

    @Value("${spring.ai.chat.memory.repository.redis.password:}")
    private String password;

    @Value("${spring.ai.chat.memory.repository.redis.index-name:chat-memory-idx}")
    private String indexName;

    @Value("${spring.ai.chat.memory.repository.redis.key-prefix:chat-memory:}")
    private String keyPrefix;

    @Value("${spring.ai.chat.memory.repository.redis.username:}")
    private String user;


    @Bean
    RedisChatMemoryRepository chatMemoryRepository() {
        if (Text.isNull(user) && Text.isNull(password)) {

            return RedisChatMemoryRepository.builder()
                    .jedisClient(RedisClient.builder().hostAndPort(host, port)
                            .build())
                    .indexName(indexName)
                    .keyPrefix(keyPrefix)
                    .timeToLive(Duration.ofHours(24))
                    .build();

        } else {

            return RedisChatMemoryRepository.builder()
                    .jedisClient(RedisClient.builder().hostAndPort(host, port)
                            .clientConfig(DefaultJedisClientConfig.builder()
                                    .password(password)
                                    .user(user)
                                    .clientName(applicationName)
                                    .build())
                            .build())
                    .indexName(indexName)
                    .keyPrefix(keyPrefix)
                    .timeToLive(Duration.ofHours(24))
                    .build();
        }
    }
}
