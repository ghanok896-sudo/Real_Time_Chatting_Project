package com.company.realtimechat.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.company.realtimechat.entity.ChatRoom;

public interface ChatRoomRepository
        extends JpaRepository<ChatRoom, Long> {

    boolean existsByRoomName(
            String roomName);

    Optional<ChatRoom> findByRoomName(
            String roomName);

}