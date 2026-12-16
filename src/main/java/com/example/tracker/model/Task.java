package com.example.tracker.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Tasks")
public class Task {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private LocalDateTime dueDate;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.INACTIVE;

    public void toggleStatus() {
        if (status == TaskStatus.COMPLETE) {
            throw new IllegalStateException("Cannot toggle a completed task.");
        }
        this.status = (this.status == TaskStatus.ACTIVE)
                ? TaskStatus.INACTIVE
                : TaskStatus.ACTIVE;
    }

    public void updateDetails(String title, String description, LocalDateTime dueDate) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }

        if (description != null) {
            this.description = description;
        }

        if (dueDate != null) {
            this.dueDate = dueDate;
        }
    }

    public void complete() {
        this.status = TaskStatus.COMPLETE;
    }

    public void reopen() {
        this.status = TaskStatus.ACTIVE;
    }
}
