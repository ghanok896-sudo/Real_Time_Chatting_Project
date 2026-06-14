package com.company.realtimechat.service.impl;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.company.realtimechat.entity.ChatMessage;
import com.company.realtimechat.repository.ChatMessageRepository;
import com.company.realtimechat.service.ChatMessageService;

@Service
public class ChatMessageServiceImpl implements ChatMessageService {

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Override
    public ChatMessage saveMessage(ChatMessage message) {

        message.setTimestamp(LocalDateTime.now());

        System.out.println("Saving Message:");
        System.out.println(message.getSender());
        System.out.println(message.getContent());
        System.out.println(message.getType());
        System.out.println(message.getRoomId());    

        return chatMessageRepository.save(message);
    }

    @Override
    public List<ChatMessage> getChatHistory(String roomId) {

        return chatMessageRepository.findByRoomIdOrderByTimestampAsc(roomId);
    }
}