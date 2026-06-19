package com.ybgdul.chitchatx.chitchat_app.Components;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

@Component
public class UserSessionsRegistry {
    
    private final Map<String, String> userToSession = new ConcurrentHashMap<>();

    public void add(String username, String sessionId) { 
        userToSession.put(username, sessionId);
    }

    public void remove(String sessionId) { 
        userToSession.values().remove(sessionId);
    }

    public boolean isOnline(String username) { 
        return userToSession.containsKey(username);
    }
 }
