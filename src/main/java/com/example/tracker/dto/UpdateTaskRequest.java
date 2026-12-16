package com.example.tracker.dto;

import java.time.LocalDateTime;

public record UpdateTaskRequest(
    String title,
    String description,
    LocalDateTime dueDate
) {
}
