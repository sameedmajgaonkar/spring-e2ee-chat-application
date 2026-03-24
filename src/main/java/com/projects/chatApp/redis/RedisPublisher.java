package com.projects.chatApp.redis;

import io.lettuce.core.RedisClient;
import io.lettuce.core.api.StatefulRedisConnection;
import org.springframework.stereotype.Component;

@Component
public class RedisPublisher {
    RedisClient client;

    public RedisPublisher(){
        client=RedisClient.create("redis://localhost:6379");

    }

    public void publish(String channelId, String message){
        StatefulRedisConnection<String, String> connect = client.connect();
        connect.sync().publish(channelId,message);
    }
}
