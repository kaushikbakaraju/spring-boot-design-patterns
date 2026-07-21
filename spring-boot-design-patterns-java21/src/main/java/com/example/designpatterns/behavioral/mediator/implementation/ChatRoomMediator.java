package com.example.designpatterns.behavioral.mediator.implementation;

import com.example.designpatterns.behavioral.mediator.dao.ChatMessageRepository;
import com.example.designpatterns.behavioral.mediator.model.ChatMessage;

/**
 * Concrete Mediator — coordinates all chat participants.
 * Participants don't communicate directly; they all talk through the mediator.
 */
public class ChatRoomMediator implements ChatMediator {
    private final ChatMessageRepository repository;

    public ChatRoomMediator(ChatMessageRepository repository) { this.repository = repository; }

    @Override
    public ChatMessage send(Long roomId, String senderUsername, String content, String messageType) {
        ChatMessage message = new ChatMessage(roomId, senderUsername, content, messageType);
        ChatMessage saved = repository.save(message);
        notifyParticipants(saved);
        return saved;
    }

    @Override
    public void notifyParticipants(ChatMessage message) {
        System.out.printf("[MEDIATOR] Room %d - %s (%s): %s%n",
                message.getRoomId(), message.getSenderUsername(), message.getMessageType(), message.getContent());
    }
}
