package com.ybgdul.chitchatx.chitchat_app.Components;

import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Component
public class WebSocketEvents {

    private final UserSessionsRegistry sessionRegistry;
    
    @EventListener
    public void handleConnect(SessionConnectedEvent event) { 
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());

        sessionRegistry.add(accessor.getUser().getName(), accessor.getSessionId());
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) { 
        sessionRegistry.remove(event.getSessionId());
    }
}
