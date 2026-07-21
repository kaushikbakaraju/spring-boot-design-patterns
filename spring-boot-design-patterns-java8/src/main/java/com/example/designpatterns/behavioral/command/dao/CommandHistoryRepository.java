package com.example.designpatterns.behavioral.command.dao;

import com.example.designpatterns.behavioral.command.model.CommandHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommandHistoryRepository extends JpaRepository<CommandHistory, Long> {
    List<CommandHistory> findByTaskIdOrderByExecutedAtDesc(Long taskId);
}
