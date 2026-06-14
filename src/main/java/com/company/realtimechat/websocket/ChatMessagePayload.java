package com.company.realtimechat.websocket;

import com.company.realtimechat.entity.MessageType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChatMessagePayload {

    private String sender;

    private String content;
    
    private MessageType type;
    
    private String roomId;

	public String getSender() { 
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public MessageType getType() {
		return type;
	}

	public void setType(MessageType type) {
		this.type = type;
	}

	public String getRoomId() {
		return roomId;
	}

	public void setRoomId(String roomId) {
		this.roomId = roomId;
	}
    
	
}