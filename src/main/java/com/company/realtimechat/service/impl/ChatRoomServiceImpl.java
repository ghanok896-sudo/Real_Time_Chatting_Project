package com.company.realtimechat.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.company.realtimechat.dto.CreateChatRoomRequest;
import com.company.realtimechat.dto.ChatRoomResponse;
import com.company.realtimechat.entity.ChatRoom;
import com.company.realtimechat.exception.ChatRoomAlreadyExistsException;
import com.company.realtimechat.exception.ResourceNotFoundException;
import com.company.realtimechat.repository.ChatRoomRepository;
import com.company.realtimechat.service.ChatRoomService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChatRoomServiceImpl
        implements ChatRoomService {

    private final ChatRoomRepository chatRoomRepository;
    
    public ChatRoomServiceImpl(
            ChatRoomRepository chatRoomRepository) {

        this.chatRoomRepository = chatRoomRepository; 
    }

    @Override
    public ChatRoomResponse createChatRoom(
            CreateChatRoomRequest request) {

        if (chatRoomRepository.existsByRoomName(
                request.getRoomName())) {

            throw new ChatRoomAlreadyExistsException(
                    "Chat room already exists");
        }

        ChatRoom room = new ChatRoom();

        room.setRoomName(
                request.getRoomName());

        room.setDescription(
                request.getDescription());

        room = chatRoomRepository.save(
                room);

        return mapToResponse(
                room);
    }

    @Override
    public List<ChatRoomResponse> getAllChatRooms() {

        return chatRoomRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ChatRoomResponse joinChatRoom(
            Long roomId) {

        ChatRoom room =
                chatRoomRepository.findById(
                                roomId) 
                        .orElseThrow(
                                () -> new ResourceNotFoundException(
                                        "Chat room not found"));

        return mapToResponse(
                room);
    }

    private ChatRoomResponse mapToResponse(
            ChatRoom room) {

    	ChatRoomResponse response = new ChatRoomResponse();

    	response.setRoomId(
    	        room.getRoomId());

    	response.setRoomName(
    	        room.getRoomName());

    	response.setDescription(
    	        room.getDescription());

    	return response;
    }

}