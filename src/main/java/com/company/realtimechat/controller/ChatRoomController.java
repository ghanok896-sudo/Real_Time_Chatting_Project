package com.company.realtimechat.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.company.realtimechat.dto.CreateChatRoomRequest;
import com.company.realtimechat.dto.ChatRoomResponse;
import com.company.realtimechat.service.ChatRoomService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chatrooms")
@RequiredArgsConstructor
public class ChatRoomController {

    private final ChatRoomService chatRoomService;
    
    public ChatRoomController(
            ChatRoomService chatRoomService) {

        this.chatRoomService = chatRoomService;
    }


    @PostMapping
    public ResponseEntity<ChatRoomResponse>
            createChatRoom(
                    @Valid
                    @RequestBody CreateChatRoomRequest request) {

        return new ResponseEntity<>(
                chatRoomService.createChatRoom(
                        request),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ChatRoomResponse>>
            getAllChatRooms() {

        return ResponseEntity.ok(
                chatRoomService.getAllChatRooms());
    }

    @GetMapping("/{roomId}")
    public ResponseEntity<ChatRoomResponse>
            joinChatRoom(
                    @PathVariable Long roomId) {

        return ResponseEntity.ok(
                chatRoomService.joinChatRoom(
                        roomId));
    }

}