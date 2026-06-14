package com.company.realtimechat.websocket;

/*
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.messaging.handler.annotation.MessageMapping; import
 * org.springframework.messaging.handler.annotation.Payload; import
 * org.springframework.messaging.handler.annotation.SendTo; import
 * org.springframework.messaging.simp.SimpMessageHeaderAccessor; import
 * org.springframework.messaging.simp.SimpMessagingTemplate; import
 * org.springframework.stereotype.Controller;
 * 
 * import com.company.realtimechat.entity.MessageType;
 * 
 * @Controller public class ChatMessageController {
 * 
 * 
 * 
 * @Autowired private SimpMessagingTemplate messagingTemplate;
 * 
 * // SEND CHAT MESSAGE
 * 
 * @MessageMapping("/chat.sendMessage") public void sendMessage(@Payload
 * ChatMessagePayload message) {
 * 
 * message.setType(MessageType.CHAT);
 * 
 * 
 * System.out.println("Sender : " + message.getSender());
 * System.out.println("Message : " + message.getContent());
 * System.out.println("Broadcasting to /topic/public");
 * System.out.println("================================");
 * 
 * messagingTemplate.convertAndSend("/topic/public", message); }
 * 
 * // USER JOIN EVENT
 * 
 * @MessageMapping("/chat.addUser") public void addUser(@Payload
 * ChatMessagePayload message, SimpMessageHeaderAccessor headerAccessor) {
 * 
 * // store username in session (VERY IMPORTANT)
 * headerAccessor.getSessionAttributes() .put("username", message.getSender());
 * 
 * message.setType(MessageType.JOIN); message.setContent(message.getSender() +
 * " joined the chat");
 * 
 * System.out.println("================================");
 * System.out.println("User Joined : " + message.getSender());
 * System.out.println("================================");
 * 
 * messagingTemplate.convertAndSend("/topic/public", message); } }
 */


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.company.realtimechat.entity.ChatMessage;
import com.company.realtimechat.entity.MessageType;
import com.company.realtimechat.service.ChatMessageService;

@Controller
public class ChatMessageController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate; 

    @Autowired
    private ChatMessageService chatMessageService;

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload ChatMessagePayload message) {

        message.setType(MessageType.CHAT);

        ChatMessage chatMessage = new ChatMessage();

        chatMessage.setSender(message.getSender());
        chatMessage.setContent(message.getContent());
        chatMessage.setType(message.getType().name());

        // Single room chat
		/* chatMessage.setRoomId("PUBLIC"); */
        
        if(message.getRoomId() == null) {
            chatMessage.setRoomId("PUBLIC");
        }
        else {
            chatMessage.setRoomId(message.getRoomId());
        }

        chatMessageService.saveMessage(chatMessage);

        System.out.println("Sender : " + message.getSender());
        System.out.println("Content : " + message.getContent());

        messagingTemplate.convertAndSend("/topic/public", message);
    }

    @MessageMapping("/chat.addUser")
    public void addUser(@Payload ChatMessagePayload message,
                        SimpMessageHeaderAccessor headerAccessor) {

        headerAccessor.getSessionAttributes()
                .put("username", message.getSender());

        message.setType(MessageType.JOIN);
        message.setContent(message.getSender() + " joined the chat");

        messagingTemplate.convertAndSend("/topic/public", message);
    }
}