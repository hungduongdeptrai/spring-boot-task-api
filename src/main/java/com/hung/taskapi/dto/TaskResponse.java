package com.hung.taskapi.dto;

import com.hung.taskapi.model.Task;
import com.hung.taskapi.model.TaskStatus;
import java.time.LocalDateTime;

public record TaskResponse(Long id, String title, String description,
                           TaskStatus status, LocalDateTime createdAt, LocalDateTime updatedAt) {
    public static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),
                task.getStatus(), task.getCreatedAt(), task.getUpdatedAt());
    }
}
