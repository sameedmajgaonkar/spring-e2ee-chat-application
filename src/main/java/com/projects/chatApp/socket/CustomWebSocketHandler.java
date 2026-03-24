package com.projects.chatApp.socket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.projects.chatApp.models.ChatMessage;
import com.projects.chatApp.redis.RedisPublisher;
import com.projects.chatApp.redis.RedisSubscriber;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

@Component
public class CustomWebSocketHandler extends TextWebSocketHandler {
    //    public final ConcurrentHashMap<String, CopyOnWriteArrayList<WebSocketSession>> roomSessions = new ConcurrentHashMap<>();
    public final WebSocketSessionManager webSocketSessionManager;
    public final SocketHelper socketHelper;
    public final RedisSubscriber redisSubscriber;
    public final RedisPublisher redisPublisher;

    public CustomWebSocketHandler(WebSocketSessionManager webSocketSessionManager, SocketHelper socketHelper, RedisSubscriber redisSubscriber, RedisPublisher redisPublisher) {
        this.webSocketSessionManager = webSocketSessionManager;
        this.socketHelper = socketHelper;
        this.redisSubscriber = redisSubscriber;
        this.redisPublisher = redisPublisher;
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String roomId = socketHelper.getRoomIdFromUrl(session);
//        roomSessions.computeIfAbsent(roomId, key -> new CopyOnWriteArrayList<>()).add(session);
        webSocketSessionManager.addSocketSession(roomId, session);
        System.out.println("New connection in room: " + roomId + ", sessionId: " + session.getId());
        redisSubscriber.subscribe(roomId);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String roomId = socketHelper.getRoomIdFromUrl(session);
        ObjectMapper objectMapper=new ObjectMapper();
        ChatMessage payload = objectMapper.readValue(message.getPayload(), ChatMessage.class);
        System.out.println(payload);
        System.out.println("Received message: " + message.getPayload() + " in room: " + roomId);
        System.out.println(session);
        redisPublisher.publish(payload.getReceiver(), message.getPayload());

//        webSocketSessionManager.roomSessions.getOrDefault(roomId, new CopyOnWriteArrayList<>())
//                .stream().filter(WebSocketSession::isOpen)
//                .forEach(openSessions -> {
//                    try {
//                        openSessions.sendMessage(new TextMessage("Room " + roomId + ": " + message.getPayload()));
//                    } catch (IOException e) {
//                        throw new RuntimeException(e);
//                    }
//                });
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        String roomId = socketHelper.getRoomIdFromUrl(session);
//        roomSessions.getOrDefault(roomId, new CopyOnWriteArrayList<>()).remove(session);
        webSocketSessionManager.removeSocketSession(roomId, session);
        System.out.println("Session closed: " + session.getId() + " in room: " + roomId);
        redisSubscriber.unSubscribe(roomId);
    }

//    private String getRoomId(WebSocketSession session) {
//        URI uri = Objects.requireNonNull(session.getUri(), "URL is not present");
//        return uri.toString().split("/chat/")[1];
//    }


}
