package com.company.realtimechat.exception;


public class ChatRoomAlreadyExistsException
        extends RuntimeException {

    public ChatRoomAlreadyExistsException(
            String message) {

        super(message);
    }

}