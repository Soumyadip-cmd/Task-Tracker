package com.example.tracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.tracker.model.Task;
import com.example.tracker.model.TaskStatus;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long>{

    // SELECT * FROM tasks WHERE status = status
    List<Task> findByStatus(TaskStatus status); 
    
    // SELECT * FROM tasks WHERE status = status ORDER BY dueDate DESC
    List<Task> findByStatusOrderByDueDateDesc(TaskStatus status);
} 
