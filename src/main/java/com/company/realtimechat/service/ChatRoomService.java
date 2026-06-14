package com.company.realtimechat.service;

import java.util.List;

import com.company.realtimechat.dto.CreateChatRoomRequest;
import com.company.realtimechat.dto.ChatRoomResponse;

public interface ChatRoomService {

    ChatRoomResponse createChatRoom(
            CreateChatRoomRequest request);

    List<ChatRoomResponse> getAllChatRooms();

    ChatRoomResponse joinChatRoom(
            Long roomId);

}
