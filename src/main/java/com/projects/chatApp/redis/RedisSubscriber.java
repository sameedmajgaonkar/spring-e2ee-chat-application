package com.projects.chatApp.redis;

import com.projects.chatApp.socket.WebSocketSessionManager;
import io.lettuce.core.RedisClient;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.api.sync.RedisPubSubCommands;
import org.springframework.stereotype.Component;

@Component
public class RedisSubscriber {
    RedisPubSubCommands<String, String> sync;
    WebSocketSessionManager webSocketSessionManager;

    public RedisSubscriber(WebSocketSessionManager webSocketSessionManager) {
        this.webSocketSessionManager = webSocketSessionManager;
        RedisClient client = RedisClient.create("redis://localhost:6379");
        StatefulRedisPubSubConnection<String, String> connection
                = client.connectPubSub();
        connection.addListener(new SubHelper(webSocketSessionManager));
        sync = connection.sync();
    }

    public void subscribe(String channel){
        sync.subscribe(channel);
    }

    public void unSubscribe(String channel){
        sync.unsubscribe(channel);
    }

}
