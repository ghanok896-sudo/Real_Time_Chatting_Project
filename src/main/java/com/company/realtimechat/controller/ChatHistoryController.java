package com.company.realtimechat.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.company.realtimechat.entity.ChatMessage;
import com.company.realtimechat.service.ChatMessageService;

@RestController
@RequestMapping("/api/messages")
public class ChatHistoryController {

    @Autowired
    private ChatMessageService chatMessageService;

    @GetMapping("/{roomId}")
    public List<ChatMessage> getChatHistory(
            @PathVariable String roomId) {

        return chatMessageService.getChatHistory(roomId);
    }

}
