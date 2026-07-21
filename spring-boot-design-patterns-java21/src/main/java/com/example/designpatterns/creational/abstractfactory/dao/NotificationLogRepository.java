package com.example.designpatterns.creational.abstractfactory.dao;

import com.example.designpatterns.creational.abstractfactory.model.NotificationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationLogRepository extends JpaRepository<NotificationLog, Long> {
    List<NotificationLog> findByRegion(String region);
    List<NotificationLog> findByComponentType(String componentType);
}
