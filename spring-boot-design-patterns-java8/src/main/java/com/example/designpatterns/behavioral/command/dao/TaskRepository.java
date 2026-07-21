package com.example.designpatterns.behavioral.command.dao;

import com.example.designpatterns.behavioral.command.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(String status);
    List<Task> findByAssignee(String assignee);
}
