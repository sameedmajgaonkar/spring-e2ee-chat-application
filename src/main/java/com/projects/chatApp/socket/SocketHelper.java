package com.projects.chatApp.socket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketSession;

import java.net.URI;
import java.util.Objects;

@Component
public class SocketHelper {

    public String getRoomIdFromUrl(WebSocketSession session){
        URI uri = Objects.requireNonNull(session.getUri(), "URL is not present");
        return uri.toString().split("/chat/")[1];
    }
}
