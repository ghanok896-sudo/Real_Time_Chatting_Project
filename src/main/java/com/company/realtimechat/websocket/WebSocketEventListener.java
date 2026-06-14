package com.company.realtimechat.websocket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

import com.company.realtimechat.entity.MessageType;

@Component
public class WebSocketEventListener {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // USER CONNECTED (JOIN EVENT)
    @EventListener
    public void handleWebSocketConnectListener(SessionConnectedEvent event) {

        System.out.println("================================");
        System.out.println("New User Connected");
        System.out.println("================================");
    }

    // USER DISCONNECTED (LEAVE EVENT)
    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {

        StompHeaderAccessor headerAccessor =
                StompHeaderAccessor.wrap(event.getMessage());

        String username = (String) headerAccessor.getSessionAttributes()
                .get("username");

        if (username != null) {

            System.out.println("================================");
            System.out.println("User Disconnected : " + username);
            System.out.println("================================");

            ChatMessagePayload message = new ChatMessagePayload();

            message.setSender(username);
            message.setType(MessageType.LEAVE);
            message.setContent(username + " left the chat");

            messagingTemplate.convertAndSend("/topic/public", message);
        }
    }
}