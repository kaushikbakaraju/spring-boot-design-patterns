package com.example.designpatterns.structural.bridge.dao;

import com.example.designpatterns.structural.bridge.model.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BridgeNotificationRepository extends JpaRepository<NotificationLog, Long> {
    List<NotificationLog> findByChannel(String channel);
    List<NotificationLog> findByMessageType(String messageType);
}
