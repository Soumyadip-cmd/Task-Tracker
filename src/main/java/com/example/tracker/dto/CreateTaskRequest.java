package com.example.tracker.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public record CreateTaskRequest(
    @NotBlank(message = "Title should not be empty")
    String title,
    String description,
    LocalDateTime dueDate
) {
}
