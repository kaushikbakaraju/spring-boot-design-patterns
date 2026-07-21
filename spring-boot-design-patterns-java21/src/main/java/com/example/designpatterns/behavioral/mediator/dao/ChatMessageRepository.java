package com.example.designpatterns.behavioral.mediator.dao;

import com.example.designpatterns.behavioral.mediator.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByRoomIdOrderBySentAtDesc(Long roomId);
    List<ChatMessage> findBySenderUsername(String username);
}
