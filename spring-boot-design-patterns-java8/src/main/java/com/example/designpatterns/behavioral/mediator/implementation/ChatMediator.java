package com.example.designpatterns.behavioral.mediator.implementation;

import com.example.designpatterns.behavioral.mediator.model.ChatMessage;

public interface ChatMediator {
    ChatMessage send(Long roomId, String senderUsername, String content, String messageType);
    void notifyParticipants(ChatMessage message);
}
