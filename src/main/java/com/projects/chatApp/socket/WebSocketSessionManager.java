package com.projects.chatApp.socket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class WebSocketSessionManager {
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<WebSocketSession>> roomSessions;

    public WebSocketSessionManager() {
        this.roomSessions =  new ConcurrentHashMap<>();;
    }

    public void addSocketSession(String roomId,WebSocketSession session){
        roomSessions.computeIfAbsent(roomId,key->new CopyOnWriteArrayList<>()).add(session);
    }
    public void removeSocketSession(String roomId, WebSocketSession session){
        roomSessions.get(roomId).remove(session);

        if (roomSessions.get(roomId).isEmpty()){
            roomSessions.remove(roomId);
        }
    }

    public CopyOnWriteArrayList<WebSocketSession> getWebSocketSessions(String roomId){
        return roomSessions.getOrDefault(roomId,new CopyOnWriteArrayList<>());
    }

}
