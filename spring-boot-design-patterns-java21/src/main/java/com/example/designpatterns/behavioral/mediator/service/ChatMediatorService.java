package com.example.designpatterns.behavioral.mediator.service;

import com.example.designpatterns.behavioral.mediator.dao.ChatMessageRepository;
import com.example.designpatterns.behavioral.mediator.dao.ChatRoomRepository;
import com.example.designpatterns.behavioral.mediator.dto.SendMessageRequest;
import com.example.designpatterns.behavioral.mediator.implementation.ChatRoomMediator;
import com.example.designpatterns.behavioral.mediator.model.ChatMessage;
import com.example.designpatterns.behavioral.mediator.model.ChatRoom;
import com.example.designpatterns.common.exception.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Service
public class ChatMediatorService {
    private final ChatRoomRepository roomRepo;
    private final ChatMessageRepository messageRepo;
    private final ChatRoomMediator mediator;

    public ChatMediatorService(ChatRoomRepository roomRepo, ChatMessageRepository messageRepo) {
        this.roomRepo = roomRepo; this.messageRepo = messageRepo;
        this.mediator = new ChatRoomMediator(messageRepo);
    }

    @PostConstruct
    public void seed() {
        if (roomRepo.count() == 0) {
            ChatRoom general = roomRepo.save(new ChatRoom("general", "General discussion"));
            mediator.send(general.getId(), "alice", "Hello everyone!", "TEXT");
            mediator.send(general.getId(), "bob", "Hi Alice! How are you?", "TEXT");
            mediator.send(general.getId(), "system", "User carol has joined", "SYSTEM");
        }
    }

    @Transactional
    public ChatRoom createRoom(String name, String topic) { return roomRepo.save(new ChatRoom(name, topic)); }

    @Transactional
    public ChatMessage sendMessage(Long roomId, SendMessageRequest request) {
        roomRepo.findById(roomId).orElseThrow(() -> new NotFoundException("Room not found: " + roomId));
        return mediator.send(roomId, request.getSenderUsername(), request.getContent(), request.getMessageType());
    }

    public List<ChatRoom> findAllRooms() { return roomRepo.findAll(); }
    public List<ChatMessage> getMessages(Long roomId) { return messageRepo.findByRoomIdOrderBySentAtDesc(roomId); }
}
