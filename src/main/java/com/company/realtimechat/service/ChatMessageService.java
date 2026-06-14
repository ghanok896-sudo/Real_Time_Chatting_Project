package com.company.realtimechat.service;

import java.util.List;

import com.company.realtimechat.entity.ChatMessage;

public interface ChatMessageService {

    ChatMessage saveMessage(ChatMessage message);

    List<ChatMessage> getChatHistory(String roomId);

}
