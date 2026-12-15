package com.hung.taskapi.dto;

import com.hung.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "title must not be blank")
        @Size(max = 200) String title,
        @Size(max = 1000) String description,
        TaskStatus status) {
}
