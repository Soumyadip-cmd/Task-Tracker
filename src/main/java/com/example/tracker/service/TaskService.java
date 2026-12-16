package com.example.tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.tracker.dto.CreateTaskRequest;
import com.example.tracker.dto.UpdateTaskRequest;
import com.example.tracker.model.Task;
import com.example.tracker.model.TaskStatus;
import com.example.tracker.repository.TaskRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatusOrderByDueDateDesc(status);
    }

    public Task createTask(CreateTaskRequest request) {
        Task newTask = Task.builder()
                            .title(request.title())
                            .description(request.description())
                            .dueDate(request.dueDate())
                            .build();

        return taskRepository.save(newTask);
    }

    @Transactional
    public Task updateTask(Long id, UpdateTaskRequest request) {
        Task task = taskRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.updateDetails(request.title(), request.description(), request.dueDate());
        return taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        
        taskRepository.delete(task);
    }

    @Transactional
    public Task toggleTask(Long id) {
        Task task = taskRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.toggleStatus();
        return taskRepository.save(task);
    }

    @Transactional
    public Task completeTask(Long id) {
        Task task = taskRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.complete();
        return taskRepository.save(task);
    }

    @Transactional
    public Task reopenTask(Long id) {
        Task task = taskRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));

        task.reopen();
        return taskRepository.save(task);
    }
}
